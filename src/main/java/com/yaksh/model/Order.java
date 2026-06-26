//package com.yaksh.model;
//
//
////import com.yaksh.domain.PaymentStatus;
////import jakarta.persistence.*;
////import lombok.*;
////
////import java.time.LocalDateTime;
////import java.util.ArrayList;
////import java.util.List;
////
////@Entity
////@Getter
////@Setter
////@AllArgsConstructor
////@NoArgsConstructor
////@EqualsAndHashCode
////public class Order {
////
////    @Id
////    @GeneratedValue(strategy = GenerationType.AUTO)
////    private Long id;
////
////    private String orderId;
////
////
////    @ManyToOne
////    private User user;
////
////    private Long sellerId;
////
////    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL,orphanRemoval = true )
////    private List<OrderItem> orderItems = new ArrayList<>();
////
////    @ManyToOne
////    private Address shippingAddress;
////
////    @Embedded
////    private PaymentDetails paymentDetails = new PaymentDetails();
////
////    private double totalMrpPrice;
////
////    private Integer totalSellingPrice;
////    private OrderStatus orderStatus;
////
////    private int totalItem;
////
////
////    private PaymentStatus paymentStatus = PaymentStatus.PENDING;
////
////    private LocalDateTime orderDate = LocalDateTime.now();
////    private LocalDateTime deliverDate = orderDate.plusDays(7);
////
////}
//
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "orders") // FIXED: SQL reserved keyword
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class Order extends OrderItem {
//    public Long getTotalSellingPrice;
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Long id;
//
//    private String orderId;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id")
//    private User user;
//
//    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<OrderItem> orderItems = new ArrayList<>();
//
//    @Enumerated(EnumType.STRING) // FIXED: Enum mapping
//    private OrderStatus orderStatus;
//
//    @Enumerated(EnumType.STRING) // FIXED
//    private com.yaksh.domain.PaymentStatus paymentStatus = com.yaksh.domain.PaymentStatus.PENDING;
//
//    @Embedded
//    private PaymentDetails paymentDetails = new PaymentDetails();
//
//    private double totalMrpPrice;
//    private Integer totalSellingPrice;
//    private int totalItem;
//
//    public void setSellerId(Long sellerId) {
//    }
//
//    public void setShippingAddress(Address address) {
//    }
//
//    public Long getSellerId() {
//        return 0L;
//    }
//}


package com.yaksh.model;

import com.yaksh.domain.OrderStatus;
import com.yaksh.domain.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders") // 'orders' table name sahi hai kyunki 'order' SQL keyword hai
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String orderId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Long sellerId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address shippingAddress;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Embedded
    private PaymentDetails paymentDetails = new PaymentDetails();

    private double totalMrpPrice;
    private Integer totalSellingPrice;
    private int totalItem;

    private LocalDateTime orderDate = LocalDateTime.now();
    private LocalDateTime deliverDate = orderDate.plusDays(7);
}