//package com.yaksh.controller;
//
//
//import com.yaksh.Exception.SellerException;
//import com.yaksh.Service.OrderService;
//import com.yaksh.Service.SellerService;
//import com.yaksh.model.Order;
//import com.yaksh.model.OrderStatus;
//import com.yaksh.model.Seller;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("api//seller/orders")
//public class SellerOrderController {
//
//
//    private final OrderService orderService;
//    private final SellerService sellerService;
//
//
//    @GetMapping()
//    public ResponseEntity<List<Order>> getAllOrderHandler(@RequestHeader("Authorization") String jwt) throws Exception {
//        Seller seller = sellerService.getSellerProfile((jwt));
//        List<Order> orders = orderService.sellersOrder(seller.getId());
//
//        return new ResponseEntity<>(orders, HttpStatus.ACCEPTED);
//    }
//
//    @PatchMapping("/{orderId}/status/{orderStatus}")
//    public ResponseEntity<Order> updateOrderHandler(@RequestHeader("Authorization") String jwt,
//                                                    @PathVariable Long orderId,
//                                                    @PathVariable OrderStatus orderStatus) throws Exception {
//        Order order=orderService.updateOrderStatus(orderId,orderStatus);
//
//        return new ResponseEntity<>(order, HttpStatus.ACCEPTED);
//    }
//}



package com.yaksh.controller;

import com.yaksh.Service.OrderService;
import com.yaksh.Service.SellerService;
import com.yaksh.model.Order;
import com.yaksh.domain.OrderStatus; // FIXED: 'model' ki jagah 'domain' wala import
import com.yaksh.model.Seller;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/seller/orders") // FIXED: Double slash '//' hata diya
public class SellerOrderController {

    private final OrderService orderService;
    private final SellerService sellerService;

    @GetMapping()
    public ResponseEntity<List<Order>> getAllOrderHandler(@RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        List<Order> orders = orderService.sellersOrder(seller.getId());

        return new ResponseEntity<>(orders, HttpStatus.ACCEPTED);
    }

    @PatchMapping("/{orderId}/status/{orderStatus}")
    public ResponseEntity<Order> updateOrderHandler(@RequestHeader("Authorization") String jwt,
                                                    @PathVariable Long orderId,
                                                    @PathVariable OrderStatus orderStatus) throws Exception {

        // Ab ye call perfectly match ho jayegi kyunki orderStatus domain wala hai
        Order order = orderService.updateOrderStatus(orderId, orderStatus);

        return new ResponseEntity<>(order, HttpStatus.ACCEPTED);
    }
}