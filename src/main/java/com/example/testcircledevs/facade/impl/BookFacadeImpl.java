package com.example.testcircledevs.facade.impl;

import com.example.testcircledevs.dto.*;
import com.example.testcircledevs.facade.inter.BookFacade;
import com.example.testcircledevs.mapper.AuthorMapper;
import com.example.testcircledevs.mapper.BookMapper;
import com.example.testcircledevs.model.*;
import com.example.testcircledevs.service.inter.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class BookFacadeImpl implements BookFacade {

    private final BookService bookService;
    private final BookMapper bookMapper;
    private final AuthorMapper authorMapper;

    @Override
    public BookDto create(BookDto bookDto) {
        Book book = bookMapper.toBook(bookDto);
        Book saveBook = bookService.createBook(book);
        return bookMapper.toBookDto(saveBook);
    }

    @Override
    public List<BookDto> getAllBooks() {
        return bookService.getAllBooks().stream()
                .map(bookMapper::toBookDto)
                .collect(Collectors.toList());
    }

    @Override
    public BookDto getBookById(Long id) {
        Optional<Book> book = bookService.getBookById(id);
        return book.map(bookMapper::toBookDto).orElse(null);
    }

    @Override
    public BookDto updateBook(BookDto bookDto) {
        Long id = bookDto.getId();
        Book book = bookService.getBookById(id).orElse(null);
        book.setTitle(book.getTitle());
        Book updateBook = bookService.updateBook(id, book);
        return bookMapper.toBookDto(updateBook);
    }

    @Override
    public void deleteBookById(Long id) {
        bookService.deleteBookById(id);
    }


}
