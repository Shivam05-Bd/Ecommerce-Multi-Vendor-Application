package com.yaksh.Service;

import com.yaksh.model.CartItem;
import com.yaksh.model.Product;
import com.yaksh.model.User;

public interface CartItemService {

    CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws Exception;
    void removeCartItem(Long userId, Long cartItemId) throws Exception;
    CartItem findItemBy(Long id) throws Exception;

    CartItem addCartItem(User user, Product product, String size, int quantity);
}
