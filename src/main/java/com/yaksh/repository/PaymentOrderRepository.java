package com.yaksh.repository;

import com.yaksh.model.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder,Long> {
    PaymentOrder findByPaymentLinkId(Long paymentId);

    PaymentOrder findByPaymentLinkId(String paymentLinkId);
}
