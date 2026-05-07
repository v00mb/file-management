package com.example.demo.mapper;

import com.example.demo.dto.FileMetadataDto;
import com.example.demo.model.FileMetadata;
import org.springframework.stereotype.Component;

@Component
public class FileMapper {

    public FileMetadataDto toDto(FileMetadata metadata) {
        return FileMetadataDto.builder()
                .fileName(metadata.getFileName())
                .customer(metadata.getCustomer())
                .type(metadata.getType())
                .date(metadata.getDate())
                .build();
    }
}