package com.ecommerce.orderservice.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.ecommerce.orderservice.enums.PaymentMethod;
import com.ecommerce.orderservice.enums.PaymentProvider;
import com.ecommerce.orderservice.enums.PaymentStatus;
import com.ecommerce.orderservice.enums.RefundStatus;



@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String paymentReference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    private Long userId;

    @Column(nullable = false)
    private BigDecimal amount;

    private String currency = "INR";

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;        // UPI, CREDIT_CARD, DEBIT_CARD, NETBANKING, WALLET, CASH

    @Enumerated(EnumType.STRING)
    private PaymentProvider paymentProvider;     //RAZORPAY, STRIPE, PAYTM, PHONEPE, CASH

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;         //PENDING, SUCCESS, FAILED, REFUNDED, PARTIALLY_REFUNDED

    private String transactionId;
    private String gatewayPaymentId;
    private String gatewayOrderId;

    private LocalDateTime paymentTime;

    private String failureReason;

    @Enumerated(EnumType.STRING)
    private RefundStatus refundStatus = RefundStatus.NOT_APPLICABLE;      //NOT_APPLICABLE, PENDING, SUCCESS, FAILED, CANCELLED, REFUNDED

    private BigDecimal refundedAmount = BigDecimal.ZERO;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
