# File-management API

A Spring Boot application for managing XML files with automatic conversion to JSON format. The API provides endpoints for uploading, retrieving, updating, and deleting files with metadata tracking.

## Features

- **XML File Upload** - Upload XML files with automatic JSON conversion
- **File Replacement** - Replace existing files without throwing exceptions
- **File Deletion** - Remove files by name
- **Content Retrieval** - Fetch file content in JSON format
- **Metadata Filtering** - Search files by date, customer, or type
- **File Validation** - Enforces naming convention: `customer_type_date.xml`
- **Exception Handling** - Global error handling with meaningful HTTP responses