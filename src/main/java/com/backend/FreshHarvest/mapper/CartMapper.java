package com.backend.FreshHarvest.mapper;

import com.backend.FreshHarvest.dtos.CartResponse;
import com.backend.FreshHarvest.models.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CartMapper {
    CartMapper INSTANCE = Mappers.getMapper(CartMapper.class);

    CartResponse cartToCartResponse(Cart cart);
}
