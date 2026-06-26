package com.yaksh.Service.impl;

import com.yaksh.Service.WishListService;
import com.yaksh.model.Product;
import com.yaksh.model.User;
import com.yaksh.model.Wishlist;
import com.yaksh.repository.WishListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class WishListServiceImpl implements WishListService {
    private final WishListRepository wishListRepository;
    @Override
    public Wishlist createWishlist(User user) {
        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        return wishListRepository.save(wishlist);
    }

    @Override
    public Wishlist getWishlistByUserId(User user) {
        Wishlist wishlist=wishListRepository.findByUserId(user.getId());
        if(wishlist==null){
            wishlist=createWishlist(user);
        }
        return wishlist;
    }

    @Override
    public Wishlist addProductWishlist(User user, Product product) {
        Wishlist wishlist=getWishlistByUserId(user);
        if(wishlist.getProducts().contains(product)){
            wishlist.getProducts().remove(product);
        }
        else wishlist.getProducts().add(product);
        return wishListRepository.save(wishlist);
    }
}
