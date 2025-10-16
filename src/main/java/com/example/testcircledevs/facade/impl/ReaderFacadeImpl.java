package com.example.testcircledevs.facade.impl;

import com.example.testcircledevs.dto.ReaderDto;
import com.example.testcircledevs.facade.inter.ReaderFacade;
import com.example.testcircledevs.mapper.ReaderMapper;
import com.example.testcircledevs.model.Reader;
import com.example.testcircledevs.service.inter.ReaderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
public class ReaderFacadeImpl implements ReaderFacade {
    private final ReaderService readerService;
    private final ReaderMapper readerMapper;

    @Override
    public ReaderDto createReader(ReaderDto readerDto) {
        Reader reader = readerMapper.toReader(readerDto);
        Reader saveReader = readerService.createReader(reader);
        return readerMapper.toDtoReader(saveReader);
    }

    @Override
    public List<ReaderDto> getAllReaders() {
        return readerService.getAllReaders().stream()
                .map(readerMapper::toDtoReader)
                .collect(Collectors.toList());
    }

    @Override
    public ReaderDto getReaderById(Long id) {
        Optional<Reader> reader = readerService.getById(id);
        return reader.map(readerMapper::toDtoReader).orElse(null);
    }

    @Override
    public ReaderDto updateReader(ReaderDto readerDto) {
        Long id = readerDto.getId();
        Reader reader = readerService.getById(id).orElse(null);
        reader.setName(readerDto.getName());
        Reader saveReader = readerService.updateReader(reader);
        return readerMapper.toDtoReader(saveReader);
    }

    @Override
    public void deleteReader(Long id) {
        readerService.deleteReaderById(id);

    }
}
