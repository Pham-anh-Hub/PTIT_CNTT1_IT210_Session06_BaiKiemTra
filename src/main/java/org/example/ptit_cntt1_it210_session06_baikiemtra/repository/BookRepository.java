package org.example.ptit_cntt1_it210_session06_baikiemtra.repository;


import org.example.ptit_cntt1_it210_session06_baikiemtra.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class BookRepository {

    private final List<Book> bookList;

    public BookRepository(List<Book> bookList) {
        this.bookList = new ArrayList<>(
                Arrays.asList(
                        new Book(1, "HarryPotter và hòn đá phù thủy", "J. K. Rowling", 120000 ),
                        new Book(2, "SherlockHolmes", "Arthur Conan Doyle", 250000),
                        new Book(3, "Conan Detective", "Gosho Aoyama", 80000),
                        new Book(4, "Tôi thấy hoa vàng trên cỏ xanh", "Nguyễn Nhật Ánh", 200000)
                )
        );
    }

    public List<Book> getAllBook(){
        return bookList;
    }

    public Book getBookById(int bookId){
        return bookList.stream().filter(book -> book.getId() == bookId).findFirst().orElse(null);
    }
}
