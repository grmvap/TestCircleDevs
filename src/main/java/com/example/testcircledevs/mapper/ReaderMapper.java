package com.example.testcircledevs.mapper;

import com.example.testcircledevs.dto.ReaderDto;
import com.example.testcircledevs.model.Reader;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReaderMapper {

    ReaderDto toDtoReader(Reader reader);
    Reader toReader(ReaderDto readerDto);
}
