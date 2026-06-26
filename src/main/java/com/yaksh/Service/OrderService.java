//package com.yaksh.Service;
//
//import com.yaksh.model.*;
//
//import java.util.List;
//import java.util.Set;
//
//public interface OrderService {
//
//    Set<com.yaksh.model.Order> createOrder(User user, Address shippingAddress, Cart cart);
//
//    Order findOrderById(long id) throws Exception;
//    List<Order> usersOrderHistory(Long userId);
//    List<Order> sellersOrder(Long sellerId);
//    Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws Exception;
//    Order cancelOrder(Long orderId, User user) throws Exception;
//
//    OrderItem getOrderItemById(Long id) throws Exception;
//}


package com.yaksh.Service;

import com.yaksh.model.*;
import com.yaksh.domain.OrderStatus; // FIXED: Domain wala import add kiya
import java.util.List;
import java.util.Set;

public interface OrderService {

    Set<Order> createOrder(User user, Address shippingAddress, Cart cart);

    Order findOrderById(long id) throws Exception;

    List<Order> usersOrderHistory(Long userId);

    List<Order> sellersOrder(Long sellerId);

    Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws Exception;

    Order cancelOrder(Long orderId, User user) throws Exception;

    OrderItem getOrderItemById(Long id) throws Exception;
}