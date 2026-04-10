package org.example.ptit_cntt1_it210_session06_baikiemtra.controller;


import org.example.ptit_cntt1_it210_session06_baikiemtra.model.Book;
import org.example.ptit_cntt1_it210_session06_baikiemtra.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/books")
    public String showAllBook(Model model){
        List<Book> bookList = bookRepository.getAllBook();

        model.addAttribute("bookList", bookList);
        return "books";
    }

    @GetMapping("/books/detail/{id}")
    public String getDetailBook(
            @PathVariable(name = "id") int bookId,
            ModelMap modelMap
    ){
        Book targetBook = bookRepository.getBookById(bookId);
        modelMap.addAttribute("bookDetail", targetBook);
        return "book-detail";
    }
}
