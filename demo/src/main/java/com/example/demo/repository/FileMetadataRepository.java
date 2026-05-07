package com.example.demo.repository;

import com.example.demo.model.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileMetadataRepository extends JpaRepository<FileMetadata, Long> {

    List<FileMetadata> findByDate(String date);

    List<FileMetadata> findByCustomer(String customer);

    List<FileMetadata> findByType(String type);

    void deleteByFileName(String fileName);
}