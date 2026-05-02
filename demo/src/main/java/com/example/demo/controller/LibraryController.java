package com.example.demo.controller;

import com.example.demo.entity.Book;
import com.example.demo.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class LibraryController {

    @Autowired
    private LibraryService service;

    @GetMapping("/")
    public String viewBooks(Model model) {
        model.addAttribute("books", service.getAllBooks());
        return "List";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Book book = new Book();
        book.setAuthor(new com.example.demo.entity.Author());
        model.addAttribute("book", book);
        return "Add";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        try {
            service.saveBook(book);
            return "redirect:/";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", service.getBookById(id));
        return "Update";
    }
}