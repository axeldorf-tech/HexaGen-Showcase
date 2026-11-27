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
 * Unit tests for domain entity validation rules: Customer
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * Uses pure Jakarta Validation (JSR-380) without Spring context loading
 * to ensure ultra-fast domain testing (< 20ms).
 */
@DisplayName("Domain Validation Tests: Customer")
class CustomerValidationTest {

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
        Customer entity = createValidEntity();

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isEmpty();
    }



    @Test
    @DisplayName("should fail validation when fullName is blank")
    void shouldFailValidation_whenFullNameIsMissing() {
        Customer entity = new Customer(
                100, 
                "", 
                "a@a.es", 
                true, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("fullName"));
    }

    @Test
    @DisplayName("should fail validation when fullName exceeds 120 characters")
    void shouldFailValidation_whenFullNameExceedsMaxLength() {
        Customer entity = new Customer(
                100, 
                "X".repeat(120 + 1), 
                "a@a.es", 
                true, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("fullName"));
    }

    @Test
    @DisplayName("should fail validation when email is blank")
    void shouldFailValidation_whenEmailIsMissing() {
        Customer entity = new Customer(
                100, 
                "valid", 
                "", 
                true, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("email"));
    }

    @Test
    @DisplayName("should fail validation when email exceeds 180 characters")
    void shouldFailValidation_whenEmailExceedsMaxLength() {
        Customer entity = new Customer(
                100, 
                "valid", 
                "X".repeat(180 + 1), 
                true, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("email"));
    }

    @Test
    @DisplayName("should fail validation when email has invalid email format")
    void shouldFailValidation_whenEmailIsInvalidEmail() {
        Customer entity = new Customer(
                100, 
                "valid", 
                "invalid-email-string", 
                true, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("email"));
    }
    @Test
    @DisplayName("should fail validation when active is null")
    void shouldFailValidation_whenActiveIsMissing() {
        Customer entity = new Customer(
                100, 
                "valid", 
                "a@a.es", 
                null, 
                java.time.LocalDateTime.now()
        );

        Set<ConstraintViolation<Customer>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("active"));
    }





    /**
     * Helper factory method to create a valid baseline entity for testing.
     */
    private Customer createValidEntity() {
        return new Customer(
            100, 
            "valid", 
            "a@a.es", 
            true, 
            java.time.LocalDateTime.now()
        );
    }
}
