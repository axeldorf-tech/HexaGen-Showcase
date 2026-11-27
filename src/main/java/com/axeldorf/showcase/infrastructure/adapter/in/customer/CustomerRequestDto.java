package com.axeldorf.showcase.infrastructure.adapter.in.customer;




import java.time.LocalDateTime;



public record CustomerRequestDto(
    String fullName, 
    String email, 
    Boolean active, 
    LocalDateTime createdAt
) {
    public CustomerRequestDto() {
        this(null, null, null, null);
    }
}
