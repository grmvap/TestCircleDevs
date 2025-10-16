package com.example.testcircledevs.facade.impl;

import com.example.testcircledevs.dto.AuthorDto;
import com.example.testcircledevs.facade.inter.AuthorFacade;
import com.example.testcircledevs.mapper.AuthorMapper;
import com.example.testcircledevs.model.Author;
import com.example.testcircledevs.service.inter.AuthorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class AuthorFacadeImpl implements AuthorFacade {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;

    @Override
    public AuthorDto createAuthor(AuthorDto authorDto) {
        Author author = authorMapper.toAuthor(authorDto);
        Author saveAuthor = authorService.createAuthor(author);
        return authorMapper.toDtoAuthor(saveAuthor);
    }

    @Override
    public List<AuthorDto> getAllAuthors() {
        return authorService.getAuthors().stream()
                .map(authorMapper::toDtoAuthor)
                .collect(Collectors.toList());
    }

    @Override
    public AuthorDto getAuthorById(Long id) {
        Optional<Author> author = authorService.getAuthorById(id);
        return author.map(authorMapper::toDtoAuthor).orElse(null);
    }

    @Override
    public AuthorDto update(AuthorDto authorDto) {
        Long id = authorDto.getId();
        Author author = authorService.getAuthorById(id).orElse(null);
        author.setName(authorDto.getName());
        Author updateAuthor = authorService.updateAuthor(id, author);
        return authorMapper.toDtoAuthor(updateAuthor);
    }

    @Override
    public void deleteAuthorById(Long id) {
        authorService.deleteAuthorById(id);
    }
}
