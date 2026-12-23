package com.hcl.books.repository;

import com.hcl.books.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthor_NameContainingIgnoreCase(String author);

    List<Book> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT b FROM Book b JOIN FETCH b.author WHERE b.author.id = :authorId")
    List<Book> findBooksByAuthor(@Param("authorId") Long authorId);

    @Query("SELECT b FROM Book b JOIN FETCH b.author")
    List<Book> findAllWithAuthor();

    @Query(
        value = "SELECT b FROM Book b JOIN FETCH b.author",
        countQuery = "SELECT COUNT(b) FROM Book b"
    )
    Page<Book> findAllWithAuthor(Pageable pageable);
}