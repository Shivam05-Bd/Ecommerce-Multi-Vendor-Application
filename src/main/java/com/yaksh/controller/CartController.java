package com.yaksh.controller;

import com.yaksh.Exception.ProductException;
import com.yaksh.Request.AddItemRequest;
import com.yaksh.Service.CartItemService;
import com.yaksh.Service.CartService;
import com.yaksh.Service.ProductService;
import com.yaksh.Service.UserService;
import com.yaksh.model.Cart;
import com.yaksh.model.CartItem;
import com.yaksh.model.Product;
import com.yaksh.model.User;
import com.yaksh.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    private final CartItemService cartItemService;
    private final UserService userService;
    private final ProductService productService;

    // 1. Get User Cart
    @GetMapping
    public ResponseEntity<?> findUserCartHandler(@RequestHeader("Authorization") String jwt) throws Exception {
        User user = userService.findUserByJwtToken(jwt);

        if (user == null) {
            return new ResponseEntity<>(new ApiResponse("User not found or Invalid JWT"), HttpStatus.UNAUTHORIZED);
        }

        Cart cart = cartService.findUserCart(user);

        // Agar cart nahi hai toh naya banao
        if(cart == null) {
            cart = cartService.createCart(user);
        }

        return new ResponseEntity<>(cart, HttpStatus.OK);
    }

    // 2. Add Item to Cart (FIXED Syntax & Null Checks)
    @PutMapping("/add")
    public ResponseEntity<?> addItemToCart(
            @RequestBody AddItemRequest req,
            @RequestHeader("Authorization") String jwt) throws ProductException, Exception {

        if (req.getProductid() == null) {
            return new ResponseEntity<>(new ApiResponse("Product ID is missing"), HttpStatus.BAD_REQUEST);
        }

        User user = userService.findUserByJwtToken(jwt);
        Product product = productService.findProductById(req.getProductid());

        CartItem item = cartItemService.addCartItem(user,
                product,
                req.getSize(),
                req.getQuantity());

        return new ResponseEntity<>(item, HttpStatus.ACCEPTED);
    }

    // 3. Delete Cart Item
    @DeleteMapping("/item/{cartItemId}")
    public ResponseEntity<ApiResponse> deleteCartItemHandler(
            @PathVariable Long cartItemId,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);
        cartItemService.removeCartItem(user.getId(), cartItemId);

        ApiResponse res = new ApiResponse();
        res.setMessage("Item removed from Cart successfully");
        return new ResponseEntity<>(res, HttpStatus.ACCEPTED);
    }

    // 4. Update Cart Item Quantity (FIXED Logic)
    @PutMapping("/item/{cartItemId}")
    public ResponseEntity<?> updateCartItemHandler(
            @PathVariable Long cartItemId,
            @RequestBody CartItem cartItem,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);

        if(cartItem.getQuantity() <= 0) {
            return new ResponseEntity<>(new ApiResponse("Quantity must be greater than 0"), HttpStatus.BAD_REQUEST);
        }

        CartItem updatedItem = cartItemService.updateCartItem(user.getId(), cartItemId, cartItem);
        return new ResponseEntity<>(updatedItem, HttpStatus.ACCEPTED);
    }
}