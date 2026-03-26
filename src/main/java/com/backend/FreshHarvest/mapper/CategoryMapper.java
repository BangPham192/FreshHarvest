package com.backend.FreshHarvest.mapper;

import com.backend.FreshHarvest.models.Category;
import com.backend.FreshHarvest.request.CreateCategoryRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CategoryMapper {
    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

    @Mapping(target = "publicId", expression = "java(java.util.UUID.randomUUID())")
    Category toEntity(CreateCategoryRequest request);
}
