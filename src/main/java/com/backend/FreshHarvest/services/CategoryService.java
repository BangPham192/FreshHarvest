package com.backend.FreshHarvest.services;

import com.backend.FreshHarvest.mapper.CategoryMapper;
import com.backend.FreshHarvest.repository.CategoryRepository;
import com.backend.FreshHarvest.request.CreateCategoryRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public void createCategory(List<CreateCategoryRequest> requests) {
        requests.stream()
                .map(CategoryMapper.INSTANCE::toEntity)
                .forEach(categoryRepository::save);
    }
}
