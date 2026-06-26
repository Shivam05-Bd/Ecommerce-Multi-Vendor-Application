package com.yaksh.controller;


import com.yaksh.Exception.ProductException;
import com.yaksh.Service.ProductService;
import com.yaksh.Service.UserService;
import com.yaksh.Service.WishListService;
import com.yaksh.model.Product;
import com.yaksh.model.User;
import com.yaksh.model.Wishlist;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.WatchService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishListService wishListService;
    private final UserService userService;
    private final ProductService productService;

    @GetMapping()
    public ResponseEntity<Wishlist> getWishlistByUserId(
            @RequestHeader("Authorization") String jwt)
            throws Exception{
        User user = userService.findUserByJwt(jwt);
        Wishlist wishlist = wishListService.getWishlistByUserId(user);
        return ResponseEntity.ok(wishlist);
    }

    @PatchMapping("/add-product/{productId}")
    public ResponseEntity<Wishlist> addProductToWishlist(
            @PathVariable Long productId,
            @RequestHeader("Authorization") String jwt) throws Exception {
        Product product = productService.findProductById(productId);
        User user = userService.findUserByJwtToken(jwt);
        Wishlist updateWishlist = wishListService.addProductWishlist(user,product);
        return ResponseEntity.ok(updateWishlist);
    }
}

