package com.axeldorf.showcase.domain.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;


/**
 * Unit tests for domain entity validation rules: CustomerOrder
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * Uses pure Jakarta Validation (JSR-380) without Spring context loading
 * to ensure ultra-fast domain testing (< 20ms).
 */
@DisplayName("Domain Validation Tests: CustomerOrder")
class CustomerOrderValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            validator = factory.getValidator();
        }
    }

    @Test
    @DisplayName("should pass validation when entity is instantiated with valid state")
    void shouldPassValidation_whenValidEntity() {
        CustomerOrder entity = createValidEntity();

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isEmpty();
    }



    @Test
    @DisplayName("should fail validation when customerId is null")
    void shouldFailValidation_whenCustomerIdIsMissing() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                null, 
                "valid", 
                java.math.BigDecimal.TEN, 
                "valid", 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("customerId"));
    }


    @Test
    @DisplayName("should fail validation when orderCode is blank")
    void shouldFailValidation_whenOrderCodeIsMissing() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "", 
                java.math.BigDecimal.TEN, 
                "valid", 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("orderCode"));
    }

    @Test
    @DisplayName("should fail validation when orderCode exceeds 40 characters")
    void shouldFailValidation_whenOrderCodeExceedsMaxLength() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "X".repeat(40 + 1), 
                java.math.BigDecimal.TEN, 
                "valid", 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("orderCode"));
    }

    @Test
    @DisplayName("should fail validation when totalAmount is null")
    void shouldFailValidation_whenTotalAmountIsMissing() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "valid", 
                null, 
                "valid", 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("totalAmount"));
    }


    @Test
    @DisplayName("should fail validation when status is blank")
    void shouldFailValidation_whenStatusIsMissing() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "valid", 
                java.math.BigDecimal.TEN, 
                "", 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("status"));
    }

    @Test
    @DisplayName("should fail validation when status exceeds 30 characters")
    void shouldFailValidation_whenStatusExceedsMaxLength() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "valid", 
                java.math.BigDecimal.TEN, 
                "X".repeat(30 + 1), 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("status"));
    }

    @Test
    @DisplayName("should fail validation when orderedAt is null")
    void shouldFailValidation_whenOrderedAtIsMissing() {
        CustomerOrder entity = new CustomerOrder(
                100, 
                100, 
                "valid", 
                java.math.BigDecimal.TEN, 
                "valid", 
                null
        );

        Set<ConstraintViolation<CustomerOrder>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("orderedAt"));
    }



    /**
     * Helper factory method to create a valid baseline entity for testing.
     */
    private CustomerOrder createValidEntity() {
        return new CustomerOrder(
            100, 
            100, 
            "valid", 
            java.math.BigDecimal.TEN, 
            "valid", 
            java.time.LocalDateTime.now()
        );
    }
}
