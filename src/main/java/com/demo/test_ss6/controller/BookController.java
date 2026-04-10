package com.demo.test_ss6.controller;

import com.demo.test_ss6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
@Controller
@RequestMapping({"/","/books"})
public class BookController {
    private static List<Book> bookList = new ArrayList<>();

    static {
        bookList.add(new Book(1, "Java", "An Hai Dung ", 360000));
        bookList.add(new Book(2, "C++", "Nguyen Hon Loan", 150000));
        bookList.add(new Book(3, "C", "Nguyen Huy Hoan", 180000));
        bookList.add(new Book(4, "HTML", "Ha Thi Minh Trang", 40000));
    }

    @GetMapping
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookList);
        return "book-list";
    }

    @GetMapping("/{id}")
    public String getBookDetail(@PathVariable("id") int id, Model model) {
        Book book = bookList.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        model.addAttribute("book", book);
        return "book-detail";
    }
}
