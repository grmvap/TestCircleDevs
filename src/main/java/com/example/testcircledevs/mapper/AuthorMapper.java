package com.example.testcircledevs.mapper;

import com.example.testcircledevs.dto.AuthorDto;
import com.example.testcircledevs.model.Author;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AuthorMapper {

    AuthorDto toDtoAuthor(Author author);
    Author toAuthor(AuthorDto authorDto);

}
