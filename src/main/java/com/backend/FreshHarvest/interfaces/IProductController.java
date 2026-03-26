package com.backend.FreshHarvest.interfaces;

import com.backend.FreshHarvest.dtos.ProductResponse;
import com.backend.FreshHarvest.request.CreateProductRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public interface IProductController {

    @GetMapping("all")
    List<ProductResponse> getAllProducts();

    @PostMapping
    void createProduct(@RequestBody List<CreateProductRequest> request);
}
