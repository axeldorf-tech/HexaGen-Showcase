package com.axeldorf.showcase.infrastructure.adapter.out.product;

import com.axeldorf.showcase.domain.model.Product;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;



import java.math.BigDecimal;


import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = {ProductMapperImpl.class})
@DisplayName("Persistence Mapper Tests: Product")
class ProductMapperTest {

    @Autowired
    private ProductMapper mapper;

    @Nested
    @DisplayName("toEntity() mapping")
    class ToEntityMapping {

        @Test
        @DisplayName("should map domain to entity correctly")
        void shouldMapDomainToEntity() {
            // Given
            Product domain = createValidDomain();

            // When
            ProductEntity entity = mapper.toEntity(domain);

            // Then
            assertThat(entity).isNotNull();
            assertThat(entity.getId()).isEqualTo(domain.id());
            assertThat(entity.getSku()).isEqualTo(domain.sku());
            assertThat(entity.getName()).isEqualTo(domain.name());
            assertThat(entity.getDescription()).isEqualTo(domain.description());
            assertThat(entity.getUnit_price()).isEqualTo(domain.unitPrice());
            assertThat(entity.getStock()).isEqualTo(domain.stock());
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
            ProductEntity entity = createValidEntity();

            // When
            Product domain = mapper.toDomain(entity);

            // Then
            assertThat(domain).isNotNull();
            assertThat(domain.id()).isEqualTo(entity.getId());
            assertThat(domain.sku()).isEqualTo(entity.getSku());
            assertThat(domain.name()).isEqualTo(entity.getName());
            assertThat(domain.description()).isEqualTo(entity.getDescription());
            assertThat(domain.unitPrice()).isEqualTo(entity.getUnit_price());
            assertThat(domain.stock()).isEqualTo(entity.getStock());
        }

        @Test
        @DisplayName("should return null when entity is null")
        void shouldReturnNullWhenEntityIsNull() {
            assertThat(mapper.toDomain(null)).isNull();
        }
    }

    // --- Helpers for Dummy Data ---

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

    private ProductEntity createValidEntity() {
        ProductEntity entity = new ProductEntity();
        entity.setId(1);
        entity.setSku("test");
        entity.setName("test");
        entity.setDescription("test");
        entity.setUnit_price(BigDecimal.ONE);
        entity.setStock(1);
        return entity;
    }
}
