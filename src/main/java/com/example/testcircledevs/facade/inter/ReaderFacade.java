package com.example.testcircledevs.facade.inter;

import com.example.testcircledevs.dto.ReaderDto;
import java.util.List;

public interface ReaderFacade {

    ReaderDto createReader(ReaderDto readerDto);
    List<ReaderDto> getAllReaders();
    ReaderDto getReaderById(Long id);
    ReaderDto updateReader(ReaderDto readerDto);
    void deleteReader(Long id);
}
