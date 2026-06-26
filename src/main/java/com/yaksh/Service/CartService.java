////package com.yaksh.Service;
////
////import com.yaksh.model.Cart;
////import com.yaksh.model.CartItem;
////import com.yaksh.model.Product;
////import com.yaksh.model.User;
////
////public interface CartService {
////
////    Cart createCart(User user);
////
////    CartItem addCartItem(User user, Product product, String size, int quantity);
////
////    static Cart findUserCart(User user);
////}
//
//
//package com.yaksh.Service;
//
//import com.yaksh.model.Cart;
//import com.yaksh.model.CartItem;
//import com.yaksh.model.Product;
//import com.yaksh.model.User;
//
//public interface CartService {
//
//    Cart createCart(User user);
//
//    CartItem addCartItem(User user, Product product, String size, int quantity);
//
//    static Cart findUserCart(User user);
//}

package com.yaksh.Service;

import com.yaksh.model.Cart;
import com.yaksh.model.CartItem;
import com.yaksh.model.Product;
import com.yaksh.model.User;

public interface CartService {

    Cart createCart(User user);

    CartItem addCartItem(User user, Product product, String size, int quantity);

    Cart findUserCart(User user);
}