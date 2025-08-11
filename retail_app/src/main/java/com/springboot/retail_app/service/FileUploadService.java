package com.springboot.retail_app.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {

    String uploadFiles(MultipartFile file);

    boolean deleteFile(String imgUrl);
}
