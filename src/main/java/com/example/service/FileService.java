package com.example.service;

import com.example.domain.requests.FileUpload;

public interface FileService {
    String createFileImage(FileUpload fileUpload, String targetPath);

    void deleteFileImage(String filePath);
}
