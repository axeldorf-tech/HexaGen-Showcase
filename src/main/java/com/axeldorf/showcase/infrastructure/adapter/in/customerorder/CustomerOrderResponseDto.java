package com.axeldorf.showcase.infrastructure.adapter.in.customerorder;




import java.time.LocalDateTime;
import java.math.BigDecimal;


/**
 * Response DTO for CustomerOrder
 */
public record CustomerOrderResponseDto(
    Integer id, 
    Integer customerId, 
    String orderCode, 
    BigDecimal totalAmount, 
    String status, 
    LocalDateTime orderedAt
) {
    public CustomerOrderResponseDto() {
        this(null, null, null, null, null, null);
    }
}
