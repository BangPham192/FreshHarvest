package com.backend.FreshHarvest.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CreateProductRequest {
    private String name;
    private String description;
    private String imageUrl;
    private BigDecimal price;
    private int stockQty;
    private String categoryName;
    private BigDecimal rating;
    private int reviewsCount;
    private String origin;
    private String longDescription;
}
