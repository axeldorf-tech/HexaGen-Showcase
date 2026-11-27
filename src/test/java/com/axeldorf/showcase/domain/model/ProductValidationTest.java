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
 * Unit tests for domain entity validation rules: Product
 * Layer: Domain (Core)
 *
 * ARCHITECTURAL NOTE:
 * Uses pure Jakarta Validation (JSR-380) without Spring context loading
 * to ensure ultra-fast domain testing (< 20ms).
 */
@DisplayName("Domain Validation Tests: Product")
class ProductValidationTest {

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
        Product entity = createValidEntity();

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isEmpty();
    }



    @Test
    @DisplayName("should fail validation when sku is blank")
    void shouldFailValidation_whenSkuIsMissing() {
        Product entity = new Product(
                100, 
                "", 
                "valid", 
                "valid", 
                java.math.BigDecimal.TEN, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("sku"));
    }

    @Test
    @DisplayName("should fail validation when sku exceeds 50 characters")
    void shouldFailValidation_whenSkuExceedsMaxLength() {
        Product entity = new Product(
                100, 
                "X".repeat(50 + 1), 
                "valid", 
                "valid", 
                java.math.BigDecimal.TEN, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("sku"));
    }

    @Test
    @DisplayName("should fail validation when name is blank")
    void shouldFailValidation_whenNameIsMissing() {
        Product entity = new Product(
                100, 
                "valid", 
                "", 
                "valid", 
                java.math.BigDecimal.TEN, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("name"));
    }

    @Test
    @DisplayName("should fail validation when name exceeds 150 characters")
    void shouldFailValidation_whenNameExceedsMaxLength() {
        Product entity = new Product(
                100, 
                "valid", 
                "X".repeat(150 + 1), 
                "valid", 
                java.math.BigDecimal.TEN, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("name"));
    }


    @Test
    @DisplayName("should fail validation when description exceeds 500 characters")
    void shouldFailValidation_whenDescriptionExceedsMaxLength() {
        Product entity = new Product(
                100, 
                "valid", 
                "valid", 
                "X".repeat(500 + 1), 
                java.math.BigDecimal.TEN, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("description"));
    }

    @Test
    @DisplayName("should fail validation when unitPrice is null")
    void shouldFailValidation_whenUnitPriceIsMissing() {
        Product entity = new Product(
                100, 
                "valid", 
                "valid", 
                "valid", 
                null, 
                100
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("unitPrice"));
    }


    @Test
    @DisplayName("should fail validation when stock is null")
    void shouldFailValidation_whenStockIsMissing() {
        Product entity = new Product(
                100, 
                "valid", 
                "valid", 
                "valid", 
                java.math.BigDecimal.TEN, 
                null
        );

        Set<ConstraintViolation<Product>> violations = validator.validate(entity);

        assertThat(violations).isNotEmpty();
        assertThat(violations)
                .anyMatch(v -> v.getPropertyPath().toString().equals("stock"));
    }



    /**
     * Helper factory method to create a valid baseline entity for testing.
     */
    private Product createValidEntity() {
        return new Product(
            100, 
            "valid", 
            "valid", 
            "valid", 
            java.math.BigDecimal.TEN, 
            100
        );
    }
}
