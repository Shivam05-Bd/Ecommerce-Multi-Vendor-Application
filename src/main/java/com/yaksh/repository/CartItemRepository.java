package com.yaksh.repository;

import com.yaksh.model.Cart;
import com.yaksh.model.CartItem;
import com.yaksh.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByCartAndProductAndSize(Cart cart, Product product,String size);
}
