package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.dtos.ProductResponse;
import com.backend.FreshHarvest.interfaces.IProductController;
import com.backend.FreshHarvest.request.CreateProductRequest;
import com.backend.FreshHarvest.services.ProductService;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController implements IProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @Override
    public void createProduct(List<CreateProductRequest> products) {
        productService.createProduct(products);
    }
}
