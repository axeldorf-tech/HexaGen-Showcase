package com.axeldorf.showcase.domain.model;





import java.time.LocalDateTime;
import java.math.BigDecimal;

import jakarta.validation.constraints.*;

/**
 * Domain Entity: CustomerOrder
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * This record represents the pure domain model.
 */
public record CustomerOrder(
    Integer id, 
    @NotNull(message = "customerId is required")
    Integer customerId, 
    @NotBlank(message = "orderCode must not be blank")
    @Size(max = 40, message = "orderCode cannot exceed 40 characters")
    String orderCode, 
    @NotNull(message = "totalAmount is required")
    BigDecimal totalAmount, 
    @NotBlank(message = "status must not be blank")
    @Size(max = 30, message = "status cannot exceed 30 characters")
    String status, 
    @NotNull(message = "orderedAt is required")
    LocalDateTime orderedAt
) {
    // Constructor sin parámetros para compatibilidad con serialización
    public CustomerOrder() {
        this(null, null, null, null, null, null);
    }
}
