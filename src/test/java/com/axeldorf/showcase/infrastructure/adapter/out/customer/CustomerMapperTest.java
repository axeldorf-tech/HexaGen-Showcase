package com.axeldorf.showcase.infrastructure.adapter.out.customer;

import com.axeldorf.showcase.domain.model.Customer;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;


import java.time.LocalDateTime;



import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {CustomerMapperImpl.class})
@DisplayName("Persistence Mapper Tests: Customer")
class CustomerMapperTest {

    @Autowired
    private CustomerMapper mapper;

    @Nested
    @DisplayName("toEntity() mapping")
    class ToEntityMapping {

        @Test
        @DisplayName("should map domain to entity correctly")
        void shouldMapDomainToEntity() {
            // Given
            Customer domain = createValidDomain();

            // When
            CustomerEntity entity = mapper.toEntity(domain);

            // Then
            assertThat(entity).isNotNull();
            assertThat(entity.getId()).isEqualTo(domain.id());
            assertThat(entity.getFull_name()).isEqualTo(domain.fullName());
            assertThat(entity.getEmail()).isEqualTo(domain.email());
            assertThat(entity.getActive()).isEqualTo(domain.active());
            assertThat(entity.getCreated_at()).isEqualTo(domain.createdAt());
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
            CustomerEntity entity = createValidEntity();

            // When
            Customer domain = mapper.toDomain(entity);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.id()).isEqualTo(entity.getId());
            assertThat(domain.fullName()).isEqualTo(entity.getFull_name());
            assertThat(domain.email()).isEqualTo(entity.getEmail());
            assertThat(domain.active()).isEqualTo(entity.getActive());
            assertThat(domain.createdAt()).isEqualTo(entity.getCreated_at());
        }

        @Test
        @DisplayName("should return null when entity is null")
        void shouldReturnNullWhenEntityIsNull() {
            assertThat(mapper.toDomain(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

    private Customer createValidDomain() {
        return new Customer(
                1, 
                "test", 
                "test", 
                true, 
                LocalDateTime.now()
        );
    }

    private CustomerEntity createValidEntity() {
        CustomerEntity entity = new CustomerEntity();
        entity.setId(1);
        entity.setFull_name("test");
        entity.setEmail("test");
        entity.setActive(true);
        entity.setCreated_at(LocalDateTime.now());
        return entity;
    }
}
