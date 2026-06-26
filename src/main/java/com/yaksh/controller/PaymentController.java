package com.yaksh.controller;
//
//
//import com.yaksh.Service.*;
//import com.yaksh.model.*;
//import com.yaksh.response.ApiResponse;
//import com.yaksh.response.PaymentLinkResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/api/payment")
//public class PaymentController {
//
//    private final PaymentService paymentService;
//    private final UserService userService;
//    private final SellerService sellerService;
//    private final OrderService orderService;
//    private final SellerReportService sellerReportService;
//    private Order order;
//    private final TransactionService transactionService;
//
//    @GetMapping("/api/payment/{paymentId}")
//    public ResponseEntity<ApiResponse> paymentSuccessHandler(
//            @PathVariable String paymentId,
//            @RequestParam String paymentLinkId,
//            @RequestHeader("Authorization") String jwt) throws Exception {
//
//        User user = userService.findUserByJwtToken(jwt);
//
//        PaymentLinkResponse paymentLinkResponse;
//
//        PaymentOrder paymentOrder = paymentService
//                .getPaymentOrderById(paymentLinkId);
//
//        boolean paymentSuccess = paymentService.ProcessPaymentOrder(
//                paymentOrder,
//                paymentId,
//                paymentLinkId
//        );
//        if (Order order:
//        paymentOrder.getOrders()){
//            {
//                transactionService.createTransaction(order);
//                Seller seller = sellerService.getSellerById(order.getSellerId());
//                SellerReport report = sellerReportService.getSellerReport(seller);
//                report.setTotalOrders(report.getTotalOrders() + 1);
//                report.setTotalEarnings(report.getTotalEarnings() + order.getTotalSellingPrice);
//                report.setTotalSales(report.getTotalSales() + order.getOrderItems().size());
//                sellerReportService.updateSellerReport(report);
//            }
//        }
//        ApiResponse res = new ApiResponse();
//        res.setMessage("Payment successful");
//
//        return new ResponseEntity<>(res, HttpStatus.CREATED);
//    }
//}


import com.yaksh.Service.*;
import com.yaksh.model.*;
import com.yaksh.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserService userService;
    private final SellerService sellerService;
    private final OrderService orderService; // Ye line theek hai
    private final SellerReportService sellerReportService;
    private final TransactionService transactionService;

    @GetMapping("/{paymentId}") // FIX: Path already starts with /api/payment from @RequestMapping
    public ResponseEntity<ApiResponse> paymentSuccessHandler(
            @PathVariable String paymentId,
            @RequestParam Long paymentLinkId,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);

        // 1. Get Payment Order
        PaymentOrder paymentOrder = paymentService.getPaymentOrderById(paymentLinkId);

        // 2. Process Payment
        boolean paymentSuccess = paymentService.ProcessPaymentOrder(
                paymentOrder,
                paymentId,
                paymentLinkId
        );

        // 3. Logic if Payment is Successful
        if (paymentSuccess) {
            // FIX: Correct For-each loop syntax
            for (Order order : paymentOrder.getOrders()) {
                transactionService.createTransaction(order);

                Seller seller = sellerService.getSellerById(order.getSellerId());
                SellerReport report = sellerReportService.getSellerReport(seller);

                // Update Report
                report.setTotalOrders(report.getTotalOrders() + 1);

                // FIX: Added missing parentheses () for methods
                report.setTotalEarnings(report.getTotalEarnings() + order.getTotalSellingPrice());
                report.setTotalSales(report.getTotalSales() + order.getOrderItems().size());

                sellerReportService.updateSellerReport(report);
            }
        }

        ApiResponse res = new ApiResponse();
        res.setMessage(paymentSuccess ? "Payment successful" : "Payment failed");

        return new ResponseEntity<>(res, paymentSuccess ? HttpStatus.OK : HttpStatus.BAD_REQUEST);
    }
}