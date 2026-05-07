package com.example.demo.strategy;

import org.springframework.web.multipart.MultipartFile;

public interface FileProcessingStrategy {
    String process(MultipartFile file);
}