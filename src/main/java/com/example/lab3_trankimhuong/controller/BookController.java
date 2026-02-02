package com.example.lab3_trankimhuong.controller;

import com.example.lab3_trankimhuong.model.Book;
import com.example.lab3_trankimhuong.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public String booksPage(Model model,
                            @RequestParam(value = "title", required = false) String title,
                            @RequestParam(value = "author", required = false) String author) {

        List<Book> list = bookService.getAllBooks();

        if (title != null && !title.isBlank()) {
            list = list.stream()
                    .filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(title.toLowerCase()))
                    .toList();
        }

        if (author != null && !author.isBlank()) {
            list = list.stream()
                    .filter(b -> b.getAuthor() != null && b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                    .toList();
        }

        model.addAttribute("books", list);
        model.addAttribute("title", title);
        model.addAttribute("author", author);

        return "books";
    }

    @GetMapping("/books/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/books/add")
    public String addBookSubmit(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "edit-book";
    }

    @PostMapping("/books/edit/{id}")
    public String editBookSubmit(@PathVariable int id, @ModelAttribute Book updatedBook) {
        bookService.updateBook(id, updatedBook);
        return "redirect:/books";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
