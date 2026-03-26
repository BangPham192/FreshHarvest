package com.backend.FreshHarvest.interfaces;

import com.backend.FreshHarvest.request.CreateCategoryRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public interface ICategoryController {

    @PostMapping
    void createCategory(@RequestBody List<CreateCategoryRequest> requests);
}
