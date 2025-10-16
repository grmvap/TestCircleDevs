package com.example.testcircledevs.service.inter;

import com.example.testcircledevs.model.Book;
import java.util.*;

public interface BookService {

    Book createBook(Book book);
    Optional<Book> getBookById(Long id);
    List<Book> getAllBooks();
    Book updateBook(Long id, Book book);
    void deleteBookById(Long id);
}
