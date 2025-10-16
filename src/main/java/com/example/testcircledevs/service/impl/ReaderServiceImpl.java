package com.example.testcircledevs.service.impl;

import com.example.testcircledevs.model.Reader;
import com.example.testcircledevs.repository.ReaderRepository;
import com.example.testcircledevs.service.inter.ReaderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@AllArgsConstructor
public class ReaderServiceImpl implements ReaderService {

    private final ReaderRepository readerRepository;

    @Override
    public Reader createReader(Reader reader) {
        return readerRepository.save(reader);
    }

    @Override
    public Optional<Reader> getById(Long id) {
        return readerRepository.findById(id);
    }

    @Override
    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    @Override
    public Reader updateReader(Reader reader) {
        return readerRepository.save(reader);
    }

    @Override
    public void deleteReaderById(Long id) {
        readerRepository.deleteById(id);

    }
}
