package com.yaksh.repository;

import com.yaksh.model.Order;
import com.yaksh.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {


}
