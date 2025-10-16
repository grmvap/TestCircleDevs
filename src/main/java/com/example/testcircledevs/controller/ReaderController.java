package com.example.testcircledevs.controller;

import com.example.testcircledevs.dto.ReaderDto;
import com.example.testcircledevs.facade.inter.ReaderFacade;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/reader")
public class ReaderController {

    private final ReaderFacade readerFacade;

    @PostMapping("/create")
    public ResponseEntity<ReaderDto> createReader(@RequestBody ReaderDto readerDto) {
        ReaderDto reader = readerFacade.createReader(readerDto);
        return ResponseEntity.ok(reader);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReaderDto> getReaderById(@PathVariable("id") Long id) {
        ReaderDto reader = readerFacade.getReaderById(id);
        return ResponseEntity.ok(reader);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ReaderDto>> getAllReaders(){
        List<ReaderDto> readers = readerFacade.getAllReaders();
        return ResponseEntity.ok(readers);
    }

    @PutMapping("/update")
    public ResponseEntity<ReaderDto> updateReader(@RequestBody ReaderDto readerDto){
        ReaderDto reader = readerFacade.updateReader(readerDto);
        return ResponseEntity.ok(reader);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ReaderDto> deleteReader(@PathVariable("id") Long id){
        readerFacade.deleteReader(id);
        return ResponseEntity.noContent().build();
    }

}
