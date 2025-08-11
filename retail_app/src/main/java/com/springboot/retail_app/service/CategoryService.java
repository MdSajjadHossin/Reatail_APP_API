package com.springboot.retail_app.service;

import com.springboot.retail_app.entity.Category;
import com.springboot.retail_app.io.CategoryRequest;
import com.springboot.retail_app.io.CategoryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface CategoryService {

    CategoryResponse addCategory(CategoryRequest request, MultipartFile file) throws IOException;
    List<CategoryResponse> loadAllCategory();
    void deleteCategory(String categoryId);
}
