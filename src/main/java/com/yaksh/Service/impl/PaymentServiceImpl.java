//package com.yaksh.Service.impl;
//
//
//import com.razorpay.Payment;
//import com.razorpay.PaymentLink;
//import com.razorpay.RazorpayClient;
//import com.razorpay.RazorpayException;
//import com.stripe.Stripe;
//import com.stripe.exception.StripeException;
//import com.stripe.model.checkout.Session;
//import com.stripe.param.checkout.SessionCreateParams;
//import com.yaksh.Service.PaymentService;
//import com.yaksh.domain.PaymentMethod;
//import com.yaksh.domain.PaymentOrderStatus;
//import com.yaksh.domain.PaymentStatus;
//import com.yaksh.model.Order;
//import com.yaksh.model.PaymentOrder;
//import com.yaksh.model.User;
//import com.yaksh.repository.OrderRepository;
//import com.yaksh.repository.PaymentOrderRepository;
//import lombok.AllArgsConstructor;
//import org.json.JSONObject;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Set;
//
//import static com.stripe.Stripe.apiKey;
//
//@Service
//@AllArgsConstructor
//public class PaymentServiceImpl implements PaymentService {
//    private PaymentOrderRepository paymentOrderRepository;
//    private OrderRepository orderRepository;
//    private String apiKey="apikey";
//    private String apiSecret="apisecret";
//    //private boolean amount;
//
//    private String stripeSecretKey="stripesecretKey";
//
//
//    @Override
//    public PaymentOrder createOrder(User user, Set<Order> orders) {
//        long amount=orders.stream().mapToLong(Order::getTotalSellingPrice).sum();
//
//        PaymentOrder paymentOrder=new PaymentOrder();
//        paymentOrder.setAmount(amount);
//        paymentOrder.setUser(user);
//        paymentOrder.setOrders(orders);
//        return paymentOrderRepository.save(paymentOrder);
//    }
//
//    @Override
//    public PaymentOrder getPaymentOrderById(Long orderId) throws Exception {
//
//        return paymentOrderRepository.findByPaymentLinkId(orderId).orElseThrow(()->
//                new Exception("Payment order not found"));
//    }
//
//    public PaymentOrder getPaymentOrderById(String orderId) throws Exception {
//        PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(orderId);
//        if (paymentOrder == null) {
//            throw new Exception("payment order not found with provided payment link id");
//        }
//        return paymentOrder;
//    }
//
//    @Override
//    public PaymentOrder getPaymentOrderByPaymentId(String orderId) {
//        return null;
//    }
//
//    @Override
//    public Boolean ProcessPaymentOrder(PaymentOrder paymentOrder,
//                                       String paymentId,
//                                       String paymentLinkId) throws RazorpayException {
//        if(paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
//            RazorpayClient razorpay=new RazorpayClient(apiKey,apiSecret);
//
//            Payment payment = razorpay.payments.fetch(paymentId);
//
//            String status = payment.get("status");
//            if(status.equals("captured")){
//                Set<Order> orders=paymentOrder.getOrders();
//                for(Order order:orders){
//                    order.setPaymentStatus(PaymentStatus.COMPLETED);
//                    orderRepository.save(order);
//                }
//                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
//                paymentOrderRepository.save(paymentOrder);
//                return true;
//            }
//            paymentOrder.setStatus(PaymentOrderStatus.FAILED);
//            paymentOrderRepository.save(paymentOrder);
//            return false;
//        }
//        return false;
//    }
//
//    @Override
//    public PaymentLink createRazorpayPaymentLink(User user, Long orderId) throws RazorpayException {
//        amount=amount*100;
//
//        try {
//            RazorpayClient razorpay= new RazorpayClient(apiKey,apiSecret);
//
//            JSONObject paymentLinkRequest= new JSONObject();
//            paymentLinkRequest.put("amount", amount);
//            paymentLinkRequest.put("currency","INR");
//
//            JSONObject customer=new JSONObject();
//            customer.put("name",user.getFullName());
//            customer.put("email",user.getEmail());
//            paymentLinkRequest.put("customer",customer);
//
//            JSONObject notify=new JSONObject();
//            notify.put("email",true);
//            paymentLinkRequest.put("notify",notify);
//
//            paymentLinkRequest.put("callback_url","http://localhost:3000/payment-success/"+orderId);
//
//            paymentLinkRequest.put("callback_method","get");
//
//            PaymentLink paymentLink= razorpay.paymentLink.create(paymentLinkRequest);
//
//            String paymentLinkUrl=paymentLink.get("short_url");
//            String paymnetLinkId=paymentLink.get("id");
//
//            return paymentLink;
//
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//            throw new RazorpayException(e.getMessage());
//        }
//    }
//    @Override
//    public String createStripePaymentLink(User user,Long amount, Long orderId) throws StripeException {
//        Stripe.apiKey=stripeSecretKey;
//
//        SessionCreateParams params=SessionCreateParams.builder()
//                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
//                .setMode(SessionCreateParams.Mode.PAYMENT)
//                .setSuccessUrl("http://localhost:3000/payment-success/"+orderId)
//                .setCancelUrl("http://localhost:3000/payment-cancel")
//                .addAllLineItem((List<SessionCreateParams.LineItem>) SessionCreateParams.LineItem.builder()
//                        .setQuantity(1L)
//                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
//                                .setCurrency("usd")
//                                .setUnitAmount(amount*100)
//                                .setProductData(
//                                        SessionCreateParams.LineItem.PriceData.ProductData
//                                                .builder().setName("Yaksh Bazar Payment")
//                                                .build())
//                                        .build()
//                        ).build()
//                ).build();
//
//        Session session=Session.create(params);
//
//        return session.getUrl();
//    }
//}


package com.yaksh.Service.impl;

import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import com.yaksh.Service.PaymentService;
import com.yaksh.domain.PaymentOrderStatus;
import com.yaksh.domain.PaymentStatus;
import com.yaksh.model.Order;
import com.yaksh.model.PaymentOrder;
import com.yaksh.model.User;
import com.yaksh.repository.OrderRepository;
import com.yaksh.repository.PaymentOrderRepository;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor // AllArgsConstructor ki jagah behtar hai
public class PaymentServiceImpl implements PaymentService {

    private final PaymentOrderRepository paymentOrderRepository;
    private final OrderRepository orderRepository;

    // Inhe config file ya environment variables mein hona chahiye
    private String apiKey = "apikey";
    private String apiSecret = "apisecret";
    private String stripeSecretKey = "stripesecretKey";

    @Override
    public PaymentOrder createOrder(User user, Set<Order> orders) {
        long amount = orders.stream().mapToLong(Order::getTotalSellingPrice).sum();

        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setAmount(amount);
        paymentOrder.setUser(user);
        paymentOrder.setOrders(orders);
        paymentOrder.setStatus(PaymentOrderStatus.PENDING); // Status set karna zaroori hai
        return paymentOrderRepository.save(paymentOrder);
    }

    // Ek hi naam ke do method nahi chalenge agar parameter same type ke ho (Long/String confusion)
    @Override
    public PaymentOrder getPaymentOrderById(Long orderId) throws Exception {
        return paymentOrderRepository.findById(orderId).orElseThrow(() ->
                new Exception("Payment order not found"));
    }

    // Iska naam badal do ya logic check karo
    public PaymentOrder getPaymentOrderByPaymentLinkId(String paymentLinkId) throws Exception {
        PaymentOrder paymentOrder = paymentOrderRepository.findByPaymentLinkId(paymentLinkId);
        if (paymentOrder == null) {
            throw new Exception("payment order not found with provided payment link id");
        }
        return paymentOrder;
    }

    @Override
    public PaymentOrder getPaymentOrderByPaymentId(String orderId) {
        return null;
    }

    @Override
    public Boolean ProcessPaymentOrder(PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException {
        if (paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)) {
            RazorpayClient razorpay = new RazorpayClient(apiKey, apiSecret);
            Payment payment = razorpay.payments.fetch(paymentId);

            String status = payment.get("status");
            if (status.equals("captured")) {
                Set<Order> orders = paymentOrder.getOrders();
                for (Order order : orders) {
                    order.setPaymentStatus(PaymentStatus.COMPLETED);
                    orderRepository.save(order);
                }
                paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                paymentOrderRepository.save(paymentOrder);
                return true;
            }
            paymentOrder.setStatus(PaymentOrderStatus.FAILED);
            paymentOrderRepository.save(paymentOrder);
            return false;
        }
        return false;
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(User user, Long orderId) throws RazorpayException {
        return null;
    }

    @Override
    public PaymentLink createRazorpayPaymentLink(User user, Long amount, Long orderId) throws RazorpayException {
        // Amount ko paise mein badlo (INR 1 = 100 paise)
        long amountInPaise = amount * 100;

        try {
            RazorpayClient razorpay = new RazorpayClient(apiKey, apiSecret);

            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amountInPaise);
            paymentLinkRequest.put("currency", "INR");

            JSONObject customer = new JSONObject();
            customer.put("name", user.getFullName());
            customer.put("email", user.getEmail());
            paymentLinkRequest.put("customer", customer);

            JSONObject notify = new JSONObject();
            notify.put("email", true);
            paymentLinkRequest.put("notify", notify);

            paymentLinkRequest.put("callback_url", "http://localhost:3000/payment-success/" + orderId);
            paymentLinkRequest.put("callback_method", "get");

            return razorpay.paymentLink.create(paymentLinkRequest);

        } catch (Exception e) {
            throw new RazorpayException(e.getMessage());
        }
    }

    @Override
    public String createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException {
        Stripe.apiKey = stripeSecretKey;

        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:3000/payment-success/" + orderId)
                .setCancelUrl("http://localhost:3000/payment-cancel")
                .addLineItem(SessionCreateParams.LineItem.builder() // addAllLineItem ki jagah addLineItem
                        .setQuantity(1L)
                        .setPriceData(SessionCreateParams.LineItem.PriceData.builder()
                                .setCurrency("usd")
                                .setUnitAmount(amount * 100)
                                .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                        .setName("Yaksh Bazar Payment")
                                        .build())
                                .build())
                        .build())
                .build();

        Session session = Session.create(params);
        return session.getUrl();
    }

    @Override
    public boolean ProcessPaymentOrder(PaymentOrder paymentOrder, String paymentId, Long paymentLinkId) {
        return false;
    }
}
