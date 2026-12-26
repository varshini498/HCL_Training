package com.hcl.books.service;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookPatchRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.model.Author;
import com.hcl.books.model.Book;
import com.hcl.books.repository.AuthorRepository;
import com.hcl.books.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<BookResponse> getAllBooks(String title) {

        List<Book> books;

        if (title == null || title.isBlank()) {
            books = bookRepository.findAllWithAuthor();
        } else {
            books = bookRepository.findByTitleContainingIgnoreCase(title);
        }

        return books.stream()
                .map(this::toResponse)
                .toList();
    }

    public Page<BookResponse> getPaginatedBooks(Pageable pageable) {

        return bookRepository.findAllWithAuthor(pageable)
                .map(this::toResponse);
    }

    public BookResponse getBook(Long id) {
        return toResponse(findBook(id));
    }

    @Transactional
    public BookResponse createBook(BookRequest request) {

        validatePrice(request.price());

        Author author = findOrCreateAuthor(request.author());

        Book book = new Book(
                null,
                request.title(),
                author,
                request.price(),
                request.isbn()
        );

        return toResponse(bookRepository.save(book));
    }

    @Transactional
    public BookResponse updateBook(Long id, BookRequest request) {

        Book book = findBook(id);

        validatePrice(request.price());

        book.setTitle(request.title());
        book.setAuthor(findOrCreateAuthor(request.author()));
        book.setPrice(request.price());
        book.setIsbn(request.isbn());

        return toResponse(bookRepository.saveAndFlush(book));
    }

    @Transactional
    public BookResponse patchBook(Long id, BookPatchRequest request) {

        Book book = findBook(id);

        if (request.title() != null) {
            book.setTitle(request.title());
        }

        if (request.author() != null) {
            book.setAuthor(findOrCreateAuthor(request.author()));
        }

        if (request.price() != null) {
            validatePrice(request.price());
            book.setPrice(request.price());
        }

        if (request.isbn() != null) {
            book.setIsbn(request.isbn());
        }

        return toResponse(bookRepository.saveAndFlush(book));
    }

    @Transactional
    public void deleteBook(Long id) {
        bookRepository.delete(findBook(id));
    }

    public List<BookResponse> getBooksByAuthor(Long id) {

        if (!authorRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Author not found");
        }

        return bookRepository.findBooksByAuthor(id)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BookResponse> searchByAuthor(String author) {

        return bookRepository
                .findByAuthor_NameContainingIgnoreCase(author)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public BookResponse borrowBook(Long id, boolean fail) {

        Book book = findBook(id);

        if (book.getAvailableCopies() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "No copies available");
        }

        book.setAvailableCopies(
                book.getAvailableCopies() - 1);

        bookRepository.saveAndFlush(book);

        if (fail) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Borrow failed. Transaction rolled back.");
        }

        return toResponse(book);
    }

    private Book findBook(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));
    }

    private Author findOrCreateAuthor(String name) {

        return authorRepository.findFirstByNameIgnoreCase(name)
                .orElseGet(() ->
                        authorRepository.save(new Author(null, name)));
    }

    private void validatePrice(double price) {

        if (!Double.isFinite(price) || price <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid price");
        }
    }

    private BookResponse toResponse(Book book) {

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor().getName(),
                book.getPrice(),
                book.getIsbn(),
                book.getAvailableCopies(),
                book.getVersion()
        );
    }
    @Transactional
public BookResponse borrowWithVersion(Long id, Long version) {

    Book book = findBook(id);

    if (!book.getVersion().equals(version)) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Version conflict. Book has already been updated.");
    }

    if (book.getAvailableCopies() <= 0) {
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "No copies available");
    }

    book.setAvailableCopies(
            book.getAvailableCopies() - 1);

    try {
        bookRepository.saveAndFlush(book);
    } catch (org.springframework.dao.OptimisticLockingFailureException ex) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Concurrent update detected", ex);
    }

    return toResponse(book);
}
}