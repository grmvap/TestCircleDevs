package com.example.testcircledevs.controller;

import com.example.testcircledevs.dto.ReaderDto;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestReaderController {

    private final static String BASE_URL = "http://localhost:8080/api/reader";

    @Test
    public void testCreateReader() {
        ReaderDto readerDto = new ReaderDto();
        readerDto.setName("test reader");
        given()
                .contentType(ContentType.JSON)
                .body(readerDto)
                .when()
                .post(BASE_URL + "/create")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetReader() {
        Long readerId = 1L;
        ReaderDto readerDto = new ReaderDto();
        readerDto.setId(readerId);
        readerDto.setName("test reader");
        given()
                .when()
                .get(BASE_URL + "/" + readerId)
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetAllReaders() {
        ReaderDto reader1 = new ReaderDto();
        reader1.setId(1L);
        reader1.setName("test reader 1");
        ReaderDto reader2 = new ReaderDto();
        reader2.setId(2L);
        reader2.setName("test reader 2");
        List<ReaderDto> readers = Arrays.asList(reader1, reader2);
        given()
                .body(readers)
                .when()
                .get(BASE_URL + "/all")
                .then()
                .statusCode(200);
    }

    @Test
    public void testUpdateReader() {
        ReaderDto readerDto = new ReaderDto();
        readerDto.setId(1L);
        readerDto.setName("updated reader");
        given()
                .contentType(ContentType.JSON)
                .body(readerDto)
                .when()
                .put(BASE_URL + "/update")
                .then()
                .statusCode(200)
                .body("name", equalTo("updated reader"));
    }

    @Test
    public void testDeleteReader() {
        Long readerId = 1L;
        given()
                .when()
                .delete(BASE_URL + "/delete/" + readerId)
                .then()
                .statusCode(204);
    }
}

