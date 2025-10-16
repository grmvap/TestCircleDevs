package com.example.testcircledevs.facade.inter;

import com.example.testcircledevs.dto.AuthorDto;
import java.util.List;

public interface AuthorFacade {

    AuthorDto createAuthor(AuthorDto authorDto);
    List<AuthorDto> getAllAuthors();
    AuthorDto getAuthorById(Long id);
    AuthorDto update(AuthorDto authorDto);
    void deleteAuthorById(Long id);
}
