package com.example.testcircledevs.controller;


import com.example.testcircledevs.dto.AuthorDto;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;


import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestAuthorController {

    private final static String BASE_URL = "http://localhost:8080/api/authors";



    @Test
    public void testCreateAuthor() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setName("test");
        given()
                .contentType(ContentType.JSON)
                .body(authorDto)
                .when()
                .post(BASE_URL + "/create")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetAuthor() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(1L);
        authorDto.setName("test");
        given()
                .contentType(ContentType.JSON)
                .body(authorDto)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetAllAuthors() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(1L);
        authorDto.setName("test");
        AuthorDto authorDto2 = new AuthorDto();
        authorDto2.setId(2L);
        authorDto2.setName("test2");
        List<AuthorDto> authorDtos = Arrays.asList(authorDto, authorDto2);
        given()
                .contentType(ContentType.JSON)
                .body(authorDtos)
                .when()
                .get(BASE_URL + "/all")
                .then()
                .statusCode(200);
    }

    @Test
    public void testUpdateAuthor() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(1L);
        authorDto.setName("Updated");
        given()
                .contentType(ContentType.JSON)
                .body(authorDto)
                .when()
                .put(BASE_URL + "/update")
                .then()
                .statusCode(200)
                .body("name",equalTo("Updated"));
    }

    @Test
    public void testDeleteAuthor() {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(1L);
        authorDto.setName("test");
        given()
                .contentType(ContentType.JSON)
                .body(authorDto)
                .when()
                .delete(BASE_URL + "/delete/1")
                .then()
                .statusCode(204);
    }
}

