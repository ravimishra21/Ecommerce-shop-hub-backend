package com.ecommerce.orderservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "userId is required")
    @Column(nullable = false)
    private Long userId;

    @NotBlank(message = "orderNumber is required")
    @Column(nullable = false, unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @NotNull(message = "totalAmount is required")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @Column(precision = 10, scale = 2)
    private BigDecimal taxAmount = BigDecimal.ZERO;

    @Column(precision = 10, scale = 2)
    private BigDecimal shippingAmount = BigDecimal.ZERO;

    @NotBlank(message = "shippingFullname is required")
    @Column(length = 500)
    private String shippingFullname;

    @NotBlank(message = "shippingPhone is required")
    @Column(length = 500)
    private String shippingPhone;

    @NotBlank(message = "shippingPincode is required")
    @Column(length = 6)
    private String shippingPincode;

    @NotBlank(message = "shippingHouseNo is required")
    @Column(length = 500)
    private String shippingHouseNo;

    @NotBlank(message = "shippingArea is required")
    @Column(length = 500)
    private String shippingArea;

    @NotBlank(message = "shippingLandmark is required")
    @Column(length = 500)
    private String shippingLandmark;

    @NotBlank(message = "shippingCity is required")
    @Column(length = 500)
    private String shippingCity;

    @NotBlank(message = "shippingState is required")
    @Column(length = 500)
    private String shippingState;

    @NotBlank(message = "shippingCountry is required")
    @Column(length = 500)
    private String shippingCountry;

    @Column(length = 500)
    private String notes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY , orphanRemoval = true)
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<OrderItem> orderItems;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (orderNumber == null) {
            orderNumber = "ORD-" + System.currentTimeMillis();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum OrderStatus {
        PENDING,
        CONFIRMED,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED,
        RETURNED
    }



    
}
