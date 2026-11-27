package com.axeldorf.showcase.infrastructure.adapter.in.customer;

import com.axeldorf.showcase.domain.model.Customer;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;


import java.time.LocalDateTime;



import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CustomerWebMapperImpl.class})
@DisplayName("Web Mapper Tests: Customer")
class CustomerWebMapperTest {

    @Autowired
    private CustomerWebMapper mapper;

    @Nested
    @DisplayName("toDomain() mapping")
    class ToDomainMapping {

        @Test
        @DisplayName("should map request dto to domain correctly ignoring ID")
        void shouldMapRequestToDomain() {
            // Given
            CustomerRequestDto request = createValidRequest();

            // When
            Customer domain = mapper.toDomain(request);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.fullName()).isEqualTo(request.fullName());
            assertThat(domain.email()).isEqualTo(request.email());
            assertThat(domain.active()).isEqualTo(request.active());
            assertThat(domain.createdAt()).isEqualTo(request.createdAt());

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
            Customer domain = createValidDomain();

            // When
            CustomerResponseDto response = mapper.toResponseDto(domain);

            // Then
            assertThat(response).isNotNull();
            assertThat(response.id()).isEqualTo(domain.id());
            assertThat(response.fullName()).isEqualTo(domain.fullName());
            assertThat(response.email()).isEqualTo(domain.email());
            assertThat(response.active()).isEqualTo(domain.active());
            assertThat(response.createdAt()).isEqualTo(domain.createdAt());
        }

        @Test
        @DisplayName("should return null when domain is null")
        void shouldReturnNullWhenDomainIsNull() {
            assertThat(mapper.toResponseDto(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

    private CustomerRequestDto createValidRequest() {
        return new CustomerRequestDto(
                "test", 
                "test", 
                true, 
                LocalDateTime.now()
        );
    }

    private Customer createValidDomain() {
        return new Customer(
                1, 
                "test", 
                "test", 
                true, 
                LocalDateTime.now()
        );
    }
}
