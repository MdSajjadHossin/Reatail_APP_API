package com.springboot.retail_app.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService{
    @Override
    public String uploadFiles(MultipartFile file) {
        String fileNameExtension =  file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
        String key = UUID.randomUUID().toString()+"."+fileNameExtension;
        return key;
    }

    @Override
    public boolean deleteFile(String imgUrl) {
       String fileName = imgUrl.substring(imgUrl.lastIndexOf("/"));
       return true;
    }
}
