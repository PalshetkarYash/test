package com.example.project.service;

import com.example.project.dto.*;
import com.example.project.model.Order;

public interface CartService {
    CartDTO getCartForUser(Integer userId);
    CartDTO addItemToCart(Integer userId, AddItemToCartRequest request);
    CartDTO updateItemQuantity(Integer userId, Integer productId, UpdateQuantityRequest request);
    CartDTO removeItemFromCart(Integer userId, Integer productId);
    Order checkout(Integer userId, CheckoutRequest request);
}