package com.yaksh.model;


import com.yaksh.domain.PaymentMethod;
import com.yaksh.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class PaymentOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;

    private PaymentMethod paymentMethod;

    private String paymentLinkId;


    @ManyToOne
    private User user;

    @OneToMany
    private Set<Order> orders = new HashSet<>();

    public void setAmount(long amount) {
    }

    public PaymentOrder orElseThrow(Object paymentOrderNotFound) {
        return null;
    }

    public Long getAmount() {
        return null;
    }
}
