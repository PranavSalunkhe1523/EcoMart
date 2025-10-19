package com.example.demo.service;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CartService cartService;
    private final OrderService orderService;

    public CheckoutServiceImpl(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @Override
    public void processCheckout(User user) {
        // Place order
        orderService.placeOrder(user);

        // Clear cart
        cartService.clearCart(user);
    }
}
