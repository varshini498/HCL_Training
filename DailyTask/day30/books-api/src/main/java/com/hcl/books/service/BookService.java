package com.hcl.books.service;

import com.hcl.books.model.Book;
import com.hcl.books.model.Author;
import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookResponse;
import com.hcl.books.dto.BookPatchRequest;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books =
            new ConcurrentHashMap<>();

    private final AtomicLong nextId =
            new AtomicLong(1);

    private final Map<Long, Author> authors = Map.of(
            1L, new Author(1L, "James"),
            2L, new Author(2L, "Robert"),
            3L, new Author(3L, "Martin")
    );

    public List<BookResponse> getAllBooks(String title) {

        return books.values().stream()
                .filter(book -> title == null ||
                        book.title().toLowerCase(Locale.ROOT)
                        .contains(title.toLowerCase(Locale.ROOT)))
                .sorted(Comparator.comparing(Book::id))
                .map(this::toResponse)
                .toList();
    }

    public BookResponse getBook(Long id) {

        Book book = books.get(id);

        if (book == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found"
            );
        }

        return toResponse(book);
    }

    public BookResponse createBook(BookRequest request) {

        validatePrice(request.price());

        Long id = nextId.getAndIncrement();

        Book book = new Book(
                id,
                request.title(),
                request.author(),
                request.price(),
                request.isbn()
        );

        books.put(id, book);

        return toResponse(book);
    }

    public BookResponse updateBook(
            Long id, BookRequest request) {

        validatePrice(request.price());

        Book book = new Book(
                id,
                request.title(),
                request.author(),
                request.price(),
                request.isbn()
        );

        if (books.replace(id, book) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found"
            );
        }

        return toResponse(book);
    }

    public void deleteBook(Long id) {

        if (books.remove(id) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Book not found"
            );
        }
    }

    public BookResponse patchBook(
            Long id, BookPatchRequest request) {

        BookResponse existing = getBook(id);

        String title = request.title() != null
                ? request.title()
                : existing.title();

        String author = request.author() != null
                ? request.author()
                : existing.author();

        double price = request.price() != null
                ? request.price()
                : existing.price();

        String isbn = request.isbn() != null
                ? request.isbn()
                : existing.isbn();

        BookRequest updatedRequest = new BookRequest(
                title,
                author,
                price,
                isbn
        );

        return updateBook(id, updatedRequest);
    }

    public List<BookResponse> getBooksByAuthor(
            Long authorId) {

        Author author = authors.get(authorId);

        if (author == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Author not found"
            );
        }

        return getAllBooks(null)
                .stream()
                .filter(book -> book.author()
                        .equalsIgnoreCase(author.name()))
                .toList();
    }

    private void validatePrice(Double price) {

        if (price == null ||
                !Double.isFinite(price) ||
                price <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be a finite positive number"
            );
        }
    }

    private BookResponse toResponse(Book book) {

        return new BookResponse(
                book.id(),
                book.title(),
                book.author(),
                book.price(),
                book.isbn()
        );
    }
}