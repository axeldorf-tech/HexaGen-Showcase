package com.axeldorf.showcase.infrastructure.adapter.in.product;

import com.axeldorf.showcase.domain.model.Product;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;



import java.math.BigDecimal;


import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {ProductWebMapperImpl.class})
@DisplayName("Web Mapper Tests: Product")
class ProductWebMapperTest {

    @Autowired
    private ProductWebMapper mapper;

    @Nested
    @DisplayName("toDomain() mapping")
    class ToDomainMapping {

        @Test
        @DisplayName("should map request dto to domain correctly ignoring ID")
        void shouldMapRequestToDomain() {
            // Given
            ProductRequestDto request = createValidRequest();

            // When
            Product domain = mapper.toDomain(request);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.sku()).isEqualTo(request.sku());
            assertThat(domain.name()).isEqualTo(request.name());
            assertThat(domain.description()).isEqualTo(request.description());
            assertThat(domain.unitPrice()).isEqualTo(request.unitPrice());
            assertThat(domain.stock()).isEqualTo(request.stock());

            assertThat(domain.id()).isNull();
        }

        @Test
        @DisplayName("should return null when request dto is null")
        void shouldReturnNullWhenRequestIsNull() {
            assertThat(mapper.toDomain(null)).isNull();
        }
    }

    @Nested
    @DisplayName("toResponseDto() mapping")
    class ToResponseDtoMapping {

        @Test
        @DisplayName("should map domain to response dto correctly")
        void shouldMapDomainToResponse() {
            // Given
            Product domain = createValidDomain();

            // When
            ProductResponseDto response = mapper.toResponseDto(domain);

            // Then
            assertThat(response).isNotNull();
            assertThat(response.id()).isEqualTo(domain.id());
            assertThat(response.sku()).isEqualTo(domain.sku());
            assertThat(response.name()).isEqualTo(domain.name());
            assertThat(response.description()).isEqualTo(domain.description());
            assertThat(response.unitPrice()).isEqualTo(domain.unitPrice());
            assertThat(response.stock()).isEqualTo(domain.stock());
        }

        @Test
        @DisplayName("should return null when domain is null")
        void shouldReturnNullWhenDomainIsNull() {
            assertThat(mapper.toResponseDto(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

    private ProductRequestDto createValidRequest() {
        return new ProductRequestDto(
                "test", 
                "test", 
                "test", 
                BigDecimal.ONE, 
                1
        );
    }

    private Product createValidDomain() {
        return new Product(
                1, 
                "test", 
                "test", 
                "test", 
                BigDecimal.ONE, 
                1
        );
    }
}
