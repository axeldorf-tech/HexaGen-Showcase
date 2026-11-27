package com.axeldorf.showcase.infrastructure.adapter.in.product;





import java.math.BigDecimal;


public record ProductRequestDto(
    String sku, 
    String name, 
    String description, 
    BigDecimal unitPrice, 
    Integer stock
) {
    public ProductRequestDto() {
        this(null, null, null, null, null);
    }
}
