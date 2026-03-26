package com.backend.FreshHarvest.controllers;

import com.backend.FreshHarvest.dtos.CartResponse;
import com.backend.FreshHarvest.interfaces.ICartController;
import com.backend.FreshHarvest.request.AddToCartRequest;
import com.backend.FreshHarvest.services.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController extends BaseController implements ICartController {
    private final ShoppingCartService shoppingCartService;

    @Autowired
    public CartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @Override
    public void addToCart(AddToCartRequest request) {
        String userEmail = getCurrentUser().getUsername();
        shoppingCartService.addToCart(userEmail, request.getProductId(), request.getQuantity());
    }

    @Override
    public CartResponse viewCart() {
        return shoppingCartService.getCartByUserEmail(getCurrentUser().getUsername());
    }
}
