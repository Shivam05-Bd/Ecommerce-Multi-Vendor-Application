//package com.yaksh.Service.impl;
//
//import com.yaksh.Service.CartService;
//import com.yaksh.model.Cart;
//import com.yaksh.model.CartItem;
//import com.yaksh.model.Product;
//import com.yaksh.model.User;
//import com.yaksh.repository.CartItemRepository;
//import com.yaksh.repository.CartRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//
//@Service
//@RequiredArgsConstructor
//public class CartServiceImpl implements CartService {
//
//    private final CartRepository cartRepository;
//    private final CartItemRepository cartItemRepository;
//
//    @Override
//    public Cart createCart(User user) {
//        // Safe Check: Agar user hi null aa raha hai
//        if (user == null) {
//            throw new RuntimeException("User object is null. Cannot create cart.");
//        }
//
//        Cart cart = new Cart();
//        cart.setUser(user);
//        cart.setCartItems(new HashSet<>());
//        cart.setTotalItem(0);
//        cart.setTotalMrpPrice(0);
//        cart.setTotalSellingPrice(0);
//        return cartRepository.save(cart);
//    }
//
//    @Override
//    public CartItem addCartItem(User user, Product product, String size, int quantity) {
//        // Pehle User Check karein
//        if (user == null) throw new RuntimeException("User not found!");
//
//        Cart cart = findUserCart(user);
//
//        // Check if item already exists
//        CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);
//
//        if(isPresent == null) {
//            CartItem cartItem = new CartItem();
//            cartItem.setProduct(product);
//            cartItem.setQuantity(quantity);
//            cartItem.setUserId(user.getId());
//            cartItem.setSize(size);
//
//            // Prices set karein
//            cartItem.setMrpPrice(quantity * product.getMrpPrice());
//            cartItem.setSellingPrice(quantity * product.getSellingPrice());
//            cartItem.setCart(cart);
//
//            return cartItemRepository.save(cartItem);
//        }
//
//        // Agar item pehle se hai, toh sirf quantity aur price update karein (Optional logic)
//        isPresent.setQuantity(isPresent.getQuantity() + quantity);
//        isPresent.setMrpPrice(isPresent.getQuantity() * product.getMrpPrice());
//        isPresent.setSellingPrice(isPresent.getQuantity() * product.getSellingPrice());
//
//        return cartItemRepository.save(isPresent);
//    }
//
//    @Override
//    public Cart findUserCart(User user) {
//        if (user == null) throw new RuntimeException("User cannot be null");
//
//        Cart cart = cartRepository.findByUserId(user.getId());
//
//        if (cart == null) {
//            return createCart(user);
//        }
//
//        int totalPrice = 0;
//        int totalSellingPrice = 0;
//        int totalItem = 0;
//
//        // FIX: Check if cartItems is not null before loop
//        if (cart.getCartItems() != null) {
//            for (CartItem cartItem : cart.getCartItems()) {
//                totalPrice += cartItem.getMrpPrice();
//                totalSellingPrice += cartItem.getSellingPrice();
//                totalItem += cartItem.getQuantity();
//            }
//        }
//
//        cart.setTotalMrpPrice(totalPrice);
//        cart.setTotalSellingPrice(totalSellingPrice);
//        cart.setTotalItem(totalItem);
//        cart.setDiscount(calculateDiscountPercentage(totalPrice, totalSellingPrice));
//
//        return cartRepository.save(cart);
//    }
//
//
//    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
//        if (mrpPrice <= 0) return 0;
//        double discount = (double) (mrpPrice - sellingPrice) / mrpPrice * 100;
//        return (int) Math.round(discount);
//    }
//}


//package com.yaksh.Service.impl;
//
//import com.yaksh.Service.CartService;
//import com.yaksh.model.Cart;
//import com.yaksh.model.CartItem;
//import com.yaksh.model.Product;
//import com.yaksh.model.User;
//import com.yaksh.repository.CartItemRepository;
//import com.yaksh.repository.CartRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//
//@Service
//@RequiredArgsConstructor
//public class CartServiceImpl implements CartService {
//
//    private final CartRepository cartRepository;
//    private final CartItemRepository cartItemRepository;
//
//    @Override
//    public Cart createCart(User user) {
//        if (user == null) {
//            throw new RuntimeException("User object is null. Cannot create cart.");
//        }
//
//        Cart cart = new Cart();
//        cart.setUser(user);
//        cart.setCartItems(new HashSet<>());
//        cart.setTotalItem(0);
//        cart.setTotalMrpPrice(0);
//        cart.setTotalSellingPrice(0);
//        return cartRepository.save(cart);
//    }
//
//    @Override
//    public CartItem addCartItem(User user, Product product, String size, int quantity) {
//        if (user == null) throw new RuntimeException("User not found!");
//
//        // Calling the implementation method
//        Cart cart = findUserCart(user);
//
//        CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);
//
//        if(isPresent == null) {
//            CartItem cartItem = new CartItem();
//            cartItem.setProduct(product);
//            cartItem.setQuantity(quantity);
//            cartItem.setUserId(user.getId());
//            cartItem.setSize(size);
//            cartItem.setMrpPrice(quantity * product.getMrpPrice());
//            cartItem.setSellingPrice(quantity * product.getSellingPrice());
//            cartItem.setCart(cart);
//
//            return cartItemRepository.save(cartItem);
//        }
//
//        // If item exists, update it
//        isPresent.setQuantity(isPresent.getQuantity() + quantity);
//        isPresent.setMrpPrice(isPresent.getQuantity() * product.getMrpPrice());
//        isPresent.setSellingPrice(isPresent.getQuantity() * product.getSellingPrice());
//
//        return cartItemRepository.save(isPresent);
//    }
//
//    @Override
//    public Cart findUserCart(User user) {
//        if (user == null) throw new RuntimeException("User cannot be null");
//
//        Cart cart = cartRepository.findByUserId(user.getId());
//
//        // Agar cart nahi milti toh nayi create karo
//        if (cart == null) {
//            return createCart(user);
//        }
//
//        int totalPrice = 0;
//        int totalSellingPrice = 0;
//        int totalItem = 0;
//
//        if (cart.getCartItems() != null) {
//            for (CartItem cartItem : cart.getCartItems()) {
//                totalPrice += cartItem.getMrpPrice();
//                totalSellingPrice += cartItem.getSellingPrice();
//                totalItem += cartItem.getQuantity();
//            }
//        }
//
//        cart.setTotalMrpPrice(totalPrice);
//        cart.setTotalSellingPrice(totalSellingPrice);
//        cart.setTotalItem(totalItem);
//        cart.setDiscount(calculateDiscountPercentage(totalPrice, totalSellingPrice));
//
//        return cartRepository.save(cart);
//    }
//
//    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
//        if (mrpPrice <= 0) return 0;
//        double discount = (double) (mrpPrice - sellingPrice) / mrpPrice * 100;
//        return (int) Math.round(discount);
//    }
//}


package com.yaksh.Service.impl;

import com.yaksh.Service.CartService;
import com.yaksh.model.Cart;
import com.yaksh.model.CartItem;
import com.yaksh.model.Product;
import com.yaksh.model.User;
import com.yaksh.repository.CartItemRepository;
import com.yaksh.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    @Override
    public Cart createCart(User user) {
        if (user == null) {
            throw new RuntimeException("User object is null. Cannot create cart.");
        }
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setCartItems(new HashSet<>());
        cart.setTotalItem(0);
        cart.setTotalMrpPrice(0);
        cart.setTotalSellingPrice(0);
        return cartRepository.save(cart);
    }

    @Override
    public CartItem addCartItem(User user, Product product, String size, int quantity) {
        if (user == null) throw new RuntimeException("User not found!");

        Cart cart = findUserCart(user);
        CartItem isPresent = cartItemRepository.findByCartAndProductAndSize(cart, product, size);

        if(isPresent == null) {
            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setUserId(user.getId());
            cartItem.setSize(size);
            cartItem.setMrpPrice(quantity * product.getMrpPrice());
            cartItem.setSellingPrice(quantity * product.getSellingPrice());
            cartItem.setCart(cart);
            return cartItemRepository.save(cartItem);
        }

        isPresent.setQuantity(isPresent.getQuantity() + quantity);
        isPresent.setMrpPrice(isPresent.getQuantity() * product.getMrpPrice());
        isPresent.setSellingPrice(isPresent.getQuantity() * product.getSellingPrice());
        return cartItemRepository.save(isPresent);
    }

    @Override
    public Cart findUserCart(User user) {
        if (user == null) throw new RuntimeException("User cannot be null");

        Cart cart = cartRepository.findByUserId(user.getId());

        if (cart == null) {
            return createCart(user);
        }

        int totalPrice = 0;
        int totalSellingPrice = 0;
        int totalItem = 0;

        if (cart.getCartItems() != null) {
            for (CartItem cartItem : cart.getCartItems()) {
                totalPrice += cartItem.getMrpPrice();
                totalSellingPrice += cartItem.getSellingPrice();
                totalItem += cartItem.getQuantity();
            }
        }

        cart.setTotalMrpPrice(totalPrice);
        cart.setTotalSellingPrice(totalSellingPrice);
        cart.setTotalItem(totalItem);
        cart.setDiscount(calculateDiscountPercentage(totalPrice, totalSellingPrice));

        return cartRepository.save(cart);
    }

    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {
        if (mrpPrice <= 0) return 0;
        double discount = (double) (mrpPrice - sellingPrice) / mrpPrice * 100;
        return (int) Math.round(discount);
    }
}