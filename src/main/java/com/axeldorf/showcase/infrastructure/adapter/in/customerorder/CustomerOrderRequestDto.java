package com.axeldorf.showcase.infrastructure.adapter.in.customerorder;




import java.time.LocalDateTime;
import java.math.BigDecimal;


public record CustomerOrderRequestDto(
    Integer customerId, 
    String orderCode, 
    BigDecimal totalAmount, 
    String status, 
    LocalDateTime orderedAt
) {
    public CustomerOrderRequestDto() {
        this(null, null, null, null, null);
    }
}
