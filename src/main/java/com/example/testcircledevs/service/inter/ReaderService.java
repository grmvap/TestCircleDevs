package com.example.testcircledevs.service.inter;

import com.example.testcircledevs.model.Reader;
import java.util.*;

public interface ReaderService {

    Reader createReader(Reader reader);
    Optional<Reader> getById(Long id);
    List<Reader> getAllReaders();
    Reader updateReader(Reader reader);
    void deleteReaderById(Long id);

}
