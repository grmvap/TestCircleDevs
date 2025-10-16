package com.example.testcircledevs.controller;

import com.example.testcircledevs.dto.AuthorDto;
import com.example.testcircledevs.facade.inter.AuthorFacade;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RequestMapping("/api/authors")
@RestController
public class AuthorController {

    private final AuthorFacade authorFacade;

    @PostMapping("/create")
    public ResponseEntity<AuthorDto> createAuthor(@RequestBody AuthorDto authorDto) {
        AuthorDto author = authorFacade.createAuthor(authorDto);
        return ResponseEntity.ok(author);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> getAuthorById(@PathVariable Long id) {
        AuthorDto author = authorFacade.getAuthorById(id);
        return ResponseEntity.ok(author);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AuthorDto>> getAllAuthors() {
        List<AuthorDto> authors = authorFacade.getAllAuthors();
        return ResponseEntity.ok(authors);
    }

    @PutMapping("/update")
    public ResponseEntity<AuthorDto> updateAuthor(@RequestBody AuthorDto authorDto) {
        AuthorDto updatedAuthor = authorFacade.update(authorDto);
        return ResponseEntity.ok(updatedAuthor);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorFacade.deleteAuthorById(id);
        return ResponseEntity.noContent().build();
    }
}
