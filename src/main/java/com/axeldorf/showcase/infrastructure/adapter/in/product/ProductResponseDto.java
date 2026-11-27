package com.axeldorf.showcase.infrastructure.adapter.in.product;





import java.math.BigDecimal;


/**
 * Response DTO for Product
 */
public record ProductResponseDto(
    Integer id, 
    String sku, 
    String name, 
    String description, 
    BigDecimal unitPrice, 
    Integer stock
) {
    public ProductResponseDto() {
        this(null, null, null, null, null, null);
    }
}
