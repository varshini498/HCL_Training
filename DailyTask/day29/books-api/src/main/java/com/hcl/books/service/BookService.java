package com.hcl.books.service;

import com.hcl.books.model.Book;
import com.hcl.books.dto.BookRequest;
import com.hcl.books.dto.BookResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import com.hcl.books.dto.BookPatchRequest;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import com.hcl.books.model.Author;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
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
                    HttpStatus.NOT_FOUND, "Book not found");
        }

        return toResponse(book);
    }

    public BookResponse createBook(BookRequest request) {
        validate(request);

        Long id = nextId.getAndIncrement();

        Book book = new Book(
                id,
                request.title(),
                request.author(),
                request.price()
        );

        books.put(id, book);

        return toResponse(book);
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        validate(request);

        Book book = new Book(
                id,
                request.title(),
                request.author(),
                request.price()
        );

        if (books.replace(id, book) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Book not found");
        }

        return toResponse(book);
    }

    public void deleteBook(Long id) {
        if (books.remove(id) == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Book not found");
        }
    }

    private void validate(BookRequest request) {
        if (request == null ||
                request.title() == null ||
                request.title().isBlank() ||
                request.author() == null ||
                request.author().isBlank() ||
                !Double.isFinite(request.price()) ||
                request.price() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid book details");
        }
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.id(),
                book.title(),
                book.author(),
                book.price()
        );
    }
    public BookResponse patchBook(Long id, BookPatchRequest request) {

    BookResponse existing = getBook(id);

    String title = request.title() != null
            ? request.title() : existing.title();

    String author = request.author() != null
            ? request.author() : existing.author();

    double price = request.price() != null
            ? request.price() : existing.price();

    BookRequest updatedRequest = new BookRequest(
            title, author, price
    );

    return updateBook(id, updatedRequest);
}
public List<BookResponse> getBooksByAuthor(Long authorId) {

    Author author = authors.get(authorId);

    if (author == null) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Author not found"
        );
    }

    return getAllBooks(null)
            .stream()
            .filter(book -> book.author()
                    .equalsIgnoreCase(author.name()))
            .toList();
}
}