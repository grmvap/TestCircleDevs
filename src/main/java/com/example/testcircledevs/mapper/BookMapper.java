package com.example.testcircledevs.mapper;

import com.example.testcircledevs.dto.BookDto;
import com.example.testcircledevs.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookMapper {
    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);
    BookDto toBookDto(Book book);
    Book toBook(BookDto bookDto);
}
