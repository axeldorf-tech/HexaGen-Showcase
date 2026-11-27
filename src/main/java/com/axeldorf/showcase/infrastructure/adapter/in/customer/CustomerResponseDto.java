package com.axeldorf.showcase.infrastructure.adapter.in.customer;




import java.time.LocalDateTime;



/**
 * Response DTO for Customer
 */
public record CustomerResponseDto(
    Integer id, 
    String fullName, 
    String email, 
    Boolean active, 
    LocalDateTime createdAt
) {
    public CustomerResponseDto() {
        this(null, null, null, null, null);
    }
}
