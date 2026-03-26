package com.backend.FreshHarvest.services;

import com.backend.FreshHarvest.dtos.ProductResponse;
import com.backend.FreshHarvest.mapper.ProductMapper;
import com.backend.FreshHarvest.models.Category;
import com.backend.FreshHarvest.models.Product;
import com.backend.FreshHarvest.repository.CategoryRepository;
import com.backend.FreshHarvest.repository.ProductRepository;
import com.backend.FreshHarvest.request.CreateProductRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                            CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
            .map(product -> {
                ProductResponse response = ProductMapper.INSTANCE.toDto(product);
                response.setCategoryName(product.getCategory().getName().toLowerCase());
                return response;
            })
            .collect(Collectors.toList());
    }

    public void createProduct(List<CreateProductRequest> products) {
        products.stream()
                .map(request -> {
                    Product product = ProductMapper.INSTANCE.toEntity(request);
                    Category category = categoryRepository.findByName(request.getCategoryName());
                    product.setCategory(category);
                    return product;
                })
                .forEach(productRepository::save);
    }
}
