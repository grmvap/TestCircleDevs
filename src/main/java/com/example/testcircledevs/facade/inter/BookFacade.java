package com.example.testcircledevs.facade.inter;

import com.example.testcircledevs.dto.BookDto;
import java.util.List;

public interface BookFacade {

    BookDto create(BookDto bookDto);
    List<BookDto> getAllBooks();
    BookDto getBookById(Long id);
    BookDto updateBook(BookDto bookDto);
    void deleteBookById(Long id);
}
