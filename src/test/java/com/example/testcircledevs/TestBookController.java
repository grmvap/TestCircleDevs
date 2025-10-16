package com.example.testcircledevs;

import com.example.testcircledevs.dto.BookDto;
import com.example.testcircledevs.facade.inter.BookFacade;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestBookController {

    BookFacade bookService;

    private final static String BASE_URL = "http://localhost:8080/api/books";

    @Test
    public void testCreateBook() {
        BookDto bookDto = new BookDto();
        bookDto.setTitle("test");
        given()
                .contentType(ContentType.JSON)
                .body(bookDto)
                .when()
                .post(BASE_URL + "/create")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetBook() {
        BookDto bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("test");
        given()
                .contentType(ContentType.JSON)
                .body(bookDto)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetAllAuthors() {
        BookDto bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("test");
        BookDto bookDto2 = new BookDto();
        bookDto2.setId(2L);
        bookDto2.setTitle("test2");
        List<BookDto> bookDtos = Arrays.asList(bookDto, bookDto2);
        given()
                .contentType(ContentType.JSON)
                .body(bookDtos)
                .when()
                .get(BASE_URL + "/all")
                .then()
                .statusCode(200);
    }

    @Test
    public void testUpdateAuthor() {
        BookDto bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("updated");
        given()
                .contentType(ContentType.JSON)
                .body(bookDto)
                .when()
                .put(BASE_URL + "/update")
                .then()
                .statusCode(200)
                .body("title",equalTo("updated"));
    }

    @Test
    public void testDeleteAuthor() {
        BookDto bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("test");
        given()
                .contentType(ContentType.JSON)
                .body(bookDto)
                .when()
                .delete(BASE_URL + "/delete/1")
                .then()
                .statusCode(204);
    }
}

