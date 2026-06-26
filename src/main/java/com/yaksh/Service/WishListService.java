package com.yaksh.Service;

import com.yaksh.model.Product;
import com.yaksh.model.User;
import com.yaksh.model.Wishlist;

public interface WishListService {

    Wishlist createWishlist(User user);
    Wishlist getWishlistByUserId(User user);
    Wishlist addProductWishlist(User user, Product product);
}
