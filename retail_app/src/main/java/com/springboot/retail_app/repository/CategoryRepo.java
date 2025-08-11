package com.springboot.retail_app.repository;

import com.springboot.retail_app.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Long> {

    Optional<Category> findByCategoryId(String categoryId);
}
