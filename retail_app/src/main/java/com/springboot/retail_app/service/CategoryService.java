package com.springboot.retail_app.service;

import com.springboot.retail_app.io.CategoryRequest;
import com.springboot.retail_app.io.CategoryResponse;

public interface CategoryService {

    CategoryResponse addCategory(CategoryRequest request);
}
