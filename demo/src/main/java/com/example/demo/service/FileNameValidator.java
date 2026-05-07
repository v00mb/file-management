package com.example.demo.service;

import com.example.demo.exception.InvalidFileNameException;
import org.springframework.stereotype.Component;

@Component
public class FileNameValidator {

    public void validate(String fileName) {
        if (fileName == null || !fileName.endsWith(".xml")) {
            throw new InvalidFileNameException("Invalid file extension or null");
        }
        String[] parts = fileName.substring(0, fileName.length() - 4).split("_");
        if (parts.length != 3) {
            throw new InvalidFileNameException("Invalid format. Expected 3 parts separated by '_'");
        }
        checkAlphanumeric(parts[0]);
        checkAlphanumeric(parts[1]);
        try {
            java.time.LocalDate.parse(parts[2]);
        } catch (java.time.format.DateTimeParseException e) {
            throw new InvalidFileNameException("Invalid date format in file name");
        }
    }

    private void checkAlphanumeric(String s) {
        if (s.isEmpty() || s.chars().anyMatch(c -> !Character.isLetterOrDigit(c) && c != '_')) {
            throw new InvalidFileNameException("Part " + s + " contains invalid characters");
        }
    }
}