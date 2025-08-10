package com.springboot.retail_app.service;

import com.springboot.retail_app.entity.Category;
import com.springboot.retail_app.io.CategoryRequest;
import com.springboot.retail_app.io.CategoryResponse;
import com.springboot.retail_app.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
    private final CategoryRepo categoryRepo;
    @Override
    public CategoryResponse addCategory(CategoryRequest request) {
        Category newCategory = convertToEnity(request);
        newCategory = categoryRepo.save(newCategory);
        return convertToResponse(newCategory);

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
