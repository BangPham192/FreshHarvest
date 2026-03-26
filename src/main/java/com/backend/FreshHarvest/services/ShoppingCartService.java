package com.backend.FreshHarvest.services;

import com.backend.FreshHarvest.dtos.CartResponse;
import com.backend.FreshHarvest.mapper.CartMapper;
import com.backend.FreshHarvest.models.Cart;
import com.backend.FreshHarvest.models.CartItem;
import com.backend.FreshHarvest.models.Product;
import com.backend.FreshHarvest.models.User;
import com.backend.FreshHarvest.repository.CartItemRepository;
import com.backend.FreshHarvest.repository.CartRepository;
import com.backend.FreshHarvest.repository.ProductRepository;
import com.backend.FreshHarvest.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ShoppingCartService {
    private UserRepository userRepository;
    private CartRepository cartRepository;
    private ProductRepository productRepository;
    private CartItemRepository cartItemRepository;

    @Autowired
    public ShoppingCartService(UserRepository userRepository,
                               CartRepository cartRepository,
                               ProductRepository productRepository,
                               CartItemRepository cartItemRepository) {

        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.cartItemRepository = cartItemRepository;
    }

    @Transactional
    public void addToCart(String userEmail, UUID productId, int quantity) {
        User user = userRepository.findByEmail(userEmail);
        Cart cart = cartRepository.findByUser(user).orElseGet(() -> cartRepository.save(new Cart(user)));

        Product product = productRepository.findByPublicId(productId);

        CartItem cartItem = cart.getCartItems().stream()
        .filter(item -> item.getProduct().getPublicId().equals(productId))
        .findFirst()
        .orElse(null);
        if (cartItem == null) {
            cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setCart(cart);
            cart.getCartItems().add(cartItem);
        } else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }

        cartRepository.save(cart);
    }

    @Transactional
    public void removeCartItem(UUID cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public CartResponse getCartByUserEmail(String userEmail) {
        User user = userRepository.findByEmail(userEmail);
        Cart cart = cartRepository.findByUser(user).orElseGet(() -> cartRepository.save(new Cart(user)));
        return CartMapper.INSTANCE.cartToCartResponse(cart);
    }
}
