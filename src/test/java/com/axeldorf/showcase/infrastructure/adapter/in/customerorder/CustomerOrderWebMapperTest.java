package com.axeldorf.showcase.infrastructure.adapter.in.customerorder;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;


import java.time.LocalDateTime;
import java.math.BigDecimal;


import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CustomerOrderWebMapperImpl.class})
@DisplayName("Web Mapper Tests: CustomerOrder")
class CustomerOrderWebMapperTest {

    @Autowired
    private CustomerOrderWebMapper mapper;

    @Nested
    @DisplayName("toDomain() mapping")
    class ToDomainMapping {

        @Test
        @DisplayName("should map request dto to domain correctly ignoring ID")
        void shouldMapRequestToDomain() {
            // Given
            CustomerOrderRequestDto request = createValidRequest();

            // When
            CustomerOrder domain = mapper.toDomain(request);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.customerId()).isEqualTo(request.customerId());
            assertThat(domain.orderCode()).isEqualTo(request.orderCode());
            assertThat(domain.totalAmount()).isEqualTo(request.totalAmount());
            assertThat(domain.status()).isEqualTo(request.status());
            assertThat(domain.orderedAt()).isEqualTo(request.orderedAt());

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
            CustomerOrder domain = createValidDomain();

            // When
            CustomerOrderResponseDto response = mapper.toResponseDto(domain);

            // Then
            assertThat(response).isNotNull();
            assertThat(response.id()).isEqualTo(domain.id());
            assertThat(response.customerId()).isEqualTo(domain.customerId());
            assertThat(response.orderCode()).isEqualTo(domain.orderCode());
            assertThat(response.totalAmount()).isEqualTo(domain.totalAmount());
            assertThat(response.status()).isEqualTo(domain.status());
            assertThat(response.orderedAt()).isEqualTo(domain.orderedAt());
        }

        @Test
        @DisplayName("should return null when domain is null")
        void shouldReturnNullWhenDomainIsNull() {
            assertThat(mapper.toResponseDto(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

    private CustomerOrderRequestDto createValidRequest() {
        return new CustomerOrderRequestDto(
                1, 
                "test", 
                BigDecimal.ONE, 
                "test", 
                LocalDateTime.now()
        );
    }

    private CustomerOrder createValidDomain() {
        return new CustomerOrder(
                1, 
                1, 
                "test", 
                BigDecimal.ONE, 
                "test", 
                LocalDateTime.now()
        );
    }
}
