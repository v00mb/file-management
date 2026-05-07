package com.example.demo.service;

import com.example.demo.dto.FileMetadataDto;
import com.example.demo.exception.FileAlreadyExistsException;
import com.example.demo.exception.FileNotFoundException;
import com.example.demo.mapper.FileMapper;
import com.example.demo.model.FileMetadata;
import com.example.demo.repository.FileMetadataRepository;
import com.example.demo.strategy.FileProcessingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileNameValidator fileNameValidator;
    private final FileProcessingStrategy fileProcessingStrategy;
    private final FileStorageService fileStorageService;
    private final FileMetadataRepository fileMetadataRepository;
    private final FileMapper fileMapper;

    public FileMetadataDto uploadFile(MultipartFile file, boolean replace) {
        String fileName = file.getOriginalFilename();
        fileNameValidator.validate(fileName);
        if (fileStorageService.fileExists(fileName) && !replace) {
            throw new FileAlreadyExistsException(
                    "File with name " + fileName + " already exists");
        }
        String jsonContent = fileProcessingStrategy.process(file);
        fileStorageService.saveFile(fileName, jsonContent);
        FileMetadata metadata = createMetadata(fileName, jsonContent);
        fileMetadataRepository.save(metadata);
        return fileMapper.toDto(metadata);
    }

    public void deleteFile(String fileName) {
        fileNameValidator.validate(fileName);
        if (!fileStorageService.fileExists(fileName)) {
            throw new FileNotFoundException("File not found: " + fileName);
        }
        fileStorageService.deleteFile(fileName);
        fileMetadataRepository.deleteByFileName(fileName);
    }

    public String getFileContent(String fileName) {
        fileNameValidator.validate(fileName);
        if (!fileStorageService.fileExists(fileName)) {
            throw new FileNotFoundException("File not found: " + fileName);
        }
        return fileStorageService.readFile(fileName);
    }

    public List<FileMetadataDto> getFilesByDate(String date) {
        return fileMetadataRepository.findByDate(date).stream()
                .map(fileMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<FileMetadataDto> getFilesByCustomer(String customer) {
        return fileMetadataRepository.findByCustomer(customer).stream()
                .map(fileMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<FileMetadataDto> getFilesByType(String type) {
        return fileMetadataRepository.findByType(type).stream()
                .map(fileMapper::toDto)
                .collect(Collectors.toList());
    }

    private FileMetadata createMetadata(String fileName, String jsonContent) {
        String[] parts = fileName.replace(".xml", "").split("_");
        return FileMetadata.builder()
                .fileName(fileName)
                .customer(parts[0])
                .type(parts[1])
                .date(parts[2])
                .jsonContent(jsonContent)
                .build();
    }
}