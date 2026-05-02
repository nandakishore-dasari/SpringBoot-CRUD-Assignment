package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private AuthorRepository authorRepo;

    @Transactional
    public void saveBook(Book book) {
        if (book.getAuthor() != null) {
            // Save author first to avoid TransientPropertyValueException
            authorRepo.save(book.getAuthor());
        }
        bookRepo.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAllBooksWithAuthors();
    }

    public Book getBookById(Long id) {
        return bookRepo.findById(id).orElse(null);
    }
}