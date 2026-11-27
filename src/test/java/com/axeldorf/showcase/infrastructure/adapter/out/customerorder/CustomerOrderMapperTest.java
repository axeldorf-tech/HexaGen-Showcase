package com.axeldorf.showcase.infrastructure.adapter.out.customerorder;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;


import java.time.LocalDateTime;
import java.math.BigDecimal;


import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CustomerOrderMapperImpl.class})
@DisplayName("Persistence Mapper Tests: CustomerOrder")
class CustomerOrderMapperTest {

    @Autowired
    private CustomerOrderMapper mapper;

    @Nested
    @DisplayName("toEntity() mapping")
    class ToEntityMapping {

        @Test
        @DisplayName("should map domain to entity correctly")
        void shouldMapDomainToEntity() {
            // Given
            CustomerOrder domain = createValidDomain();

            // When
            CustomerOrderEntity entity = mapper.toEntity(domain);

            // Then
            assertThat(entity).isNotNull();
            assertThat(entity.getId()).isEqualTo(domain.id());
            assertThat(entity.getCustomer_id()).isEqualTo(domain.customerId());
            assertThat(entity.getOrder_code()).isEqualTo(domain.orderCode());
            assertThat(entity.getTotal_amount()).isEqualTo(domain.totalAmount());
            assertThat(entity.getStatus()).isEqualTo(domain.status());
            assertThat(entity.getOrdered_at()).isEqualTo(domain.orderedAt());
        }

        @Test
        @DisplayName("should return null when domain is null")
        void shouldReturnNullWhenDomainIsNull() {
            assertThat(mapper.toEntity(null)).isNull();
        }
    }

    @Nested
    @DisplayName("toDomain() mapping")
    class ToDomainMapping {

        @Test
        @DisplayName("should map entity to domain correctly")
        void shouldMapEntityToDomain() {
            // Given
            CustomerOrderEntity entity = createValidEntity();

            // When
            CustomerOrder domain = mapper.toDomain(entity);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.id()).isEqualTo(entity.getId());
            assertThat(domain.customerId()).isEqualTo(entity.getCustomer_id());
            assertThat(domain.orderCode()).isEqualTo(entity.getOrder_code());
            assertThat(domain.totalAmount()).isEqualTo(entity.getTotal_amount());
            assertThat(domain.status()).isEqualTo(entity.getStatus());
            assertThat(domain.orderedAt()).isEqualTo(entity.getOrdered_at());
        }

        @Test
        @DisplayName("should return null when entity is null")
        void shouldReturnNullWhenEntityIsNull() {
            assertThat(mapper.toDomain(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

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

    private CustomerOrderEntity createValidEntity() {
        CustomerOrderEntity entity = new CustomerOrderEntity();
        entity.setId(1);
        entity.setCustomer_id(1);
        entity.setOrder_code("test");
        entity.setTotal_amount(BigDecimal.ONE);
        entity.setStatus("test");
        entity.setOrdered_at(LocalDateTime.now());
        return entity;
    }
}
