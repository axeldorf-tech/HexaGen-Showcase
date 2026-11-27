package com.axeldorf.showcase.domain.model;





import java.time.LocalDateTime;


import jakarta.validation.constraints.*;

/**
 * Domain Entity: Customer
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * This record represents the pure domain model.
 */
public record Customer(
    Integer id, 
    @NotBlank(message = "fullName must not be blank")
    @Size(max = 120, message = "fullName cannot exceed 120 characters")
    String fullName, 
    @NotBlank(message = "email must not be blank")
    @Size(max = 180, message = "email cannot exceed 180 characters")
    @Email(message = "Invalid email format for email")
    String email, 
    @NotNull(message = "active is required")
    Boolean active, 
    LocalDateTime createdAt
) {
    // Constructor sin parámetros para compatibilidad con serialización
    public Customer() {
        this(null, null, null, null, null);
    }
}
