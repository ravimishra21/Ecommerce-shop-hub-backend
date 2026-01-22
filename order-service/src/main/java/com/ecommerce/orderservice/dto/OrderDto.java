package com.ecommerce.orderservice.dto;

import com.ecommerce.orderservice.entity.Order;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
// import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
// @JsonIgnoreProperties({"orderItems"})  // Ignore the 'orderItems' during serialization to avoid recursion
// @JsonInclude(JsonInclude.Include.NON_NULL)  // Include non-null properties in the response
public class OrderDto {

    private Long id;

    @NotNull(message = "userId is required")
    private Long userId;

    private String orderNumber;

    private Order.OrderStatus status;

    @NotNull(message = "totalAmount is required")
    private BigDecimal totalAmount;

    private BigDecimal discountAmount = BigDecimal.ZERO;

    private BigDecimal taxAmount = BigDecimal.ZERO;

    private BigDecimal shippingAmount = BigDecimal.ZERO;   

    @NotBlank(message = "shippingFullname is required")
    private String shippingFullname;

    @NotBlank(message = "shippingPhone is required")
    private String shippingPhone;

    @NotBlank(message = "shippingPincode is required")
    private String shippingPincode;

    @NotBlank(message = "shippingHouseNo is required")
    private String shippingHouseNo;

    @NotBlank(message = "shippingArea is required")
    private String shippingArea;

    @NotBlank(message = "shippingLandmark is required")
    private String shippingLandmark;

    @NotBlank(message = "shippingCity is required")
    private String shippingCity;

    @NotBlank(message = "shippingState is required")
    private String shippingState;

    @NotBlank(message = "shippingCountry is required")
    private String shippingCountry;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private List<OrderItemDto> orderItems;

 // Optional: Override toString() to avoid including the list of orderItems in logs or serialization
 @Override
 public String toString() {
     return "OrderDto{" +
            "id=" + id +
            ", userId=" + userId +
            ", orderNumber='" + orderNumber + '\'' +
            ", status=" + status +
            ", totalAmount=" + totalAmount +
            ", shippingFullname='" + shippingFullname + '\'' +
            ", shippingPhone='" + shippingPhone + '\'' +
            ", shippingPincode='" + shippingPincode + '\'' +
            ", shippingHouseNo='" + shippingHouseNo + '\'' +
            ", shippingArea='" + shippingArea + '\'' +
            ", shippingLandmark='" + shippingLandmark + '\'' +
            ", shippingCity='" + shippingCity + '\'' +
            ", shippingState='" + shippingState + '\'' +
            ", shippingCountry='" + shippingCountry + '\'' +
            ", notes='" + notes + '\'' +
            ", createdAt=" + createdAt +
            ", updatedAt=" + updatedAt +
          //  ",P1S orderItems=" + orderItems.toString() +
            ", orderItemsCount=" + (orderItems != null ? orderItems.size() : 0) +
            '}';
 }



}
