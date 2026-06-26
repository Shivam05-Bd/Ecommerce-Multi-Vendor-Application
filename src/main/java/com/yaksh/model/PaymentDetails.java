package com.yaksh.model;

import com.yaksh.domain.PaymentStatus;
import jakarta.persistence.Embedded;
import lombok.Data;
@Data
public class PaymentDetails {

    private String paymentId;
    private String razorPaymentLinkId;
    private String razorPaymentLinkReferenceId;
    private String razorPaymentLinkStatus;
    private String razorPaymentIdZWSP;
    private PaymentStatus status;
}
