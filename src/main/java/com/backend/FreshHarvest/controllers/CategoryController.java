package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.interfaces.ICategoryController;
import com.backend.FreshHarvest.request.CreateCategoryRequest;
import com.backend.FreshHarvest.services.CategoryService;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CategoryController implements ICategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public void createCategory(List<CreateCategoryRequest> requests) {
        categoryService.createCategory(requests);
    }
}
