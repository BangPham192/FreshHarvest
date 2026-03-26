package com.backend.FreshHarvest.interfaces;

import com.backend.FreshHarvest.dtos.CartResponse;
import com.backend.FreshHarvest.request.AddToCartRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public interface ICartController {

    @PostMapping("/add")
    void addToCart(@RequestBody AddToCartRequest request);

    @GetMapping
    CartResponse viewCart();
}
