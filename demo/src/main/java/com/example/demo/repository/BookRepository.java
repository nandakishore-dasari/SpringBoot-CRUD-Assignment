package com.example.demo.repository;

import com.example.demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    // Custom query with Inner Join as requested
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findAllBooksWithAuthors();
}