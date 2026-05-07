package com.example.demo.controller;

import com.example.demo.dto.FileMetadataDto;
import com.example.demo.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileMetadataDto> uploadFile(@RequestParam MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(fileService.uploadFile(file, false));
    }

    @PutMapping("/replace")
    public ResponseEntity<FileMetadataDto> replaceFile(@RequestParam MultipartFile file) {
        return ResponseEntity.ok(fileService.uploadFile(file, true));
    }

    @DeleteMapping("/{fileName}")
    public ResponseEntity<Void> deleteFile(@PathVariable String fileName) {
        fileService.deleteFile(fileName);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{fileName}")
    public ResponseEntity<String> getFileContent(@PathVariable String fileName) {
        return ResponseEntity.ok(fileService.getFileContent(fileName));
    }

    @GetMapping("/by-date")
    public ResponseEntity<List<FileMetadataDto>> getFilesByDate(@RequestParam String date) {
        return ResponseEntity.ok(fileService.getFilesByDate(date));
    }

    @GetMapping("/by-customer")
    public ResponseEntity<List<FileMetadataDto>> getFilesByCustomer(@RequestParam String customer) {
        return ResponseEntity.ok(fileService.getFilesByCustomer(customer));
    }

    @GetMapping("/by-type")
    public ResponseEntity<List<FileMetadataDto>> getFilesByType(@RequestParam String type) {
        return ResponseEntity.ok(fileService.getFilesByType(type));
    }
}