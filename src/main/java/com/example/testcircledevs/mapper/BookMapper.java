package com.example.testcircledevs.mapper;

import com.example.testcircledevs.dto.BookDto;
import com.example.testcircledevs.model.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toBookDto(Book book);
    Book toBook(BookDto bookDto);
}
