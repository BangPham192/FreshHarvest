package com.backend.FreshHarvest.services;

import com.backend.FreshHarvest.models.*;
import com.backend.FreshHarvest.repository.CartItemRepository;
import com.backend.FreshHarvest.repository.CartRepository;
import com.backend.FreshHarvest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CheckOutService {
    private UserRepository userRepository;
    private CartRepository cartRepository;
    private CartItemRepository cartItemRepository;

    public CheckOutService(UserRepository userRepository,
                           CartRepository cartRepository) {
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
    }

    public void checkout(String userEmail) {
        User user = userRepository.findByEmail(userEmail);
        Cart cart = cartRepository.findByUser(user).orElseThrow(() ->
            new RuntimeException("Cart not found for user: " + userEmail));

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cannot checkout an empty cart.");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderItems> orderItems = new ArrayList<>();

        for (CartItem cartItem : cart.getCartItems()) {

            Product product = cartItem.getProduct();

            // Check stock availability
            if (product.getStockQty() < cartItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            // Deduct stock
            product.setStockQty(product.getStockQty() - cartItem.getQuantity());

            // Create order item
            OrderItems orderItem = new OrderItems();
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setOrder(order);
            orderItems.add(orderItem);

            // Calculate total
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
        }

        order.setOrderItems(orderItems);
        order.setTotalPrice(total);

        // Clear cart
        cart.getCartItems().clear();
        cartRepository.save(cart);
    }
}
