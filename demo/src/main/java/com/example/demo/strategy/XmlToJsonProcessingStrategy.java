package com.example.demo.strategy;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class XmlToJsonProcessingStrategy implements FileProcessingStrategy {

    private final XmlMapper xmlMapper;
    private final ObjectMapper jsonMapper;

    public XmlToJsonProcessingStrategy() {
        this.xmlMapper = new XmlMapper();
        this.jsonMapper = new ObjectMapper();
    }

    @Override
    public String process(MultipartFile file) {
        try {
            JsonNode jsonNode = xmlMapper.readTree(file.getInputStream());
            return jsonMapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(jsonNode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process XML file: " + e.getMessage());
        }
    }
}