package com.springboot.retail_app.service;

import com.springboot.retail_app.entity.Category;
import com.springboot.retail_app.io.CategoryRequest;
import com.springboot.retail_app.io.CategoryResponse;
import com.springboot.retail_app.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
    private final CategoryRepo categoryRepo;
    private final FileUploadService fileUploadService;

    @Override
    public CategoryResponse addCategory(CategoryRequest request, MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString()+"."+ StringUtils.getFilenameExtension(file.getOriginalFilename());
        Path uploadpath = Paths.get("uploads").toAbsolutePath().normalize();
        Files.createDirectories(uploadpath);
        Path targetLocation = uploadpath.resolve(fileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
        String imgUrl = "http://localhost:8080/api/v1.0/uploads/"+fileName;
        Category newCategory = convertToEnity(request);
        newCategory.setImgUrl(imgUrl);
        newCategory = categoryRepo.save(newCategory);
        return convertToResponse(newCategory);

    }

    @Override
    public List<CategoryResponse> loadAllCategory() {
        return categoryRepo.findAll()
                .stream()
                .map(category -> convertToResponse(category))
                .collect(Collectors.toList());

    }

    @Override
    public void deleteCategory(String categoryId) {
       Category existingCategory =  categoryRepo.findByCategoryId(categoryId).orElseThrow(()-> new RuntimeException("Category not found: "+categoryId));
       fileUploadService.deleteFile(existingCategory.getImgUrl());
        categoryRepo.delete(existingCategory);
    }

    private CategoryResponse convertToResponse(Category newCategory) {
        return CategoryResponse.builder()
                .categoryId(newCategory.getCategoryId())
                .name(newCategory.getName())
                .description(newCategory.getDescription())
                .bgColor(newCategory.getBgColor())
                .imgUrl(newCategory.getImgUrl())
                .createdAt(newCategory.getCreatedAt())
                .updatedAt(newCategory.getUpdatedAt())
                .build();
    }

    private Category convertToEnity(CategoryRequest request) {
        return Category.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }
}
