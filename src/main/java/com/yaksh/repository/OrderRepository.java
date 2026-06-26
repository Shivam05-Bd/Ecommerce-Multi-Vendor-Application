//package com.yaksh.repository;
//
//import com.yaksh.model.Order;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//
//public interface OrderRepository extends JpaRepository<Order,Long> {
//
//    List<Order> findUserId(Long userId);
//    List<Order> findBySellerId(Long sellerId);
//}


package com.yaksh.repository;

import com.yaksh.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // 'findUserId' ko 'findByUserId' mein badal diya
    List<Order> findByUserId(Long userId);

    List<Order> findBySellerId(Long sellerId);
}
