package com.hcl.books.service;

import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookPatchRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.model.Book;
import com.hcl.books.model.Author;
import com.hcl.books.repository.BookRepository;
import com.hcl.books.repository.AuthorRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository) {

        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }


    public List<BookResponse> getAllBooks(String title) {

        List<Book> books;

        if (title == null || title.isBlank()) {
            books = bookRepository.findAll();
        } else {
            books = bookRepository
                    .findByTitleContainingIgnoreCase(title);
        }

        return books.stream()
                .map(this::toResponse)
                .toList();
    }


    public BookResponse getBook(Long id) {

        return toResponse(findBook(id));
    }

    @Transactional
    public BookResponse createBook(BookRequest request) {

        validatePrice(request.price());

        Book book = new Book(
                null,
                request.title(),
                request.author(),
                request.price(),
                request.isbn()
        );

        return toResponse(bookRepository.save(book));
    }

    @Transactional
    public BookResponse updateBook(
            Long id, BookRequest request) {

        Book book = findBook(id);

        validatePrice(request.price());

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setPrice(request.price());
        book.setIsbn(request.isbn());

        return toResponse(bookRepository.save(book));
    }


    @Transactional
    public BookResponse patchBook(
            Long id, BookPatchRequest request) {

        Book book = findBook(id);

        if (request.title() != null) {
            book.setTitle(request.title());
        }

        if (request.author() != null) {
            book.setAuthor(request.author());
        }

        if (request.price() != null) {
            validatePrice(request.price());
            book.setPrice(request.price());
        }

        if (request.isbn() != null) {
            book.setIsbn(request.isbn());
        }

        return toResponse(bookRepository.save(book));
    }


    @Transactional
    public void deleteBook(Long id) {

        Book book = findBook(id);

        bookRepository.delete(book);
    }


    public List<BookResponse> getBooksByAuthor(Long id) {

        Author author = authorRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Author not found"
                        )
                );

        return bookRepository
                .findBooksByAuthor(author.getName())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BookResponse> searchByAuthor(String author) {

        return bookRepository
                .findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(this::toResponse)
                .toList();
    }


    private Book findBook(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Book not found"
                        )
                );
    }

   

    private void validatePrice(Double price) {

        if (price == null ||
                !Double.isFinite(price) ||
                price <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be positive and finite"
            );
        }
    }

    private BookResponse toResponse(Book book) {

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn()
        );
    }
}