package com.axeldorf.showcase.domain.model;






import java.math.BigDecimal;

import jakarta.validation.constraints.*;

/**
 * Domain Entity: Product
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * This record represents the pure domain model.
 */
public record Product(
    Integer id, 
    @NotBlank(message = "sku must not be blank")
    @Size(max = 50, message = "sku cannot exceed 50 characters")
    String sku, 
    @NotBlank(message = "name must not be blank")
    @Size(max = 150, message = "name cannot exceed 150 characters")
    String name, 
    @Size(max = 500, message = "description cannot exceed 500 characters")
    String description, 
    @NotNull(message = "unitPrice is required")
    BigDecimal unitPrice, 
    @NotNull(message = "stock is required")
    Integer stock
) {
    // Constructor sin parámetros para compatibilidad con serialización
    public Product() {
        this(null, null, null, null, null, null);
    }
}
