package com.backend.FreshHarvest.mapper;

import com.backend.FreshHarvest.dtos.ProductResponse;
import com.backend.FreshHarvest.models.Product;
import com.backend.FreshHarvest.request.CreateProductRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProductMapper {
    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    @Mapping(target = "id", source = "publicId")
    ProductResponse toDto(Product product);

    @Mapping(target = "publicId", expression = "java(java.util.UUID.randomUUID())")
    Product toEntity(CreateProductRequest request);
}
