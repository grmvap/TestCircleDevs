package com.example.testcircledevs.service.inter;

import com.example.testcircledevs.model.Author;
import java.util.*;

public interface AuthorService {

    Author createAuthor(Author author);
    Optional<Author> getAuthorById(Long id);
    List<Author> getAuthors();
    Author updateAuthor(Long id, Author author);
    void deleteAuthorById(Long id);
}
