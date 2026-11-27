package com.axeldorf.showcase.infrastructure.adapter.out.product;

import com.axeldorf.showcase.domain.model.Product;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Auto-generated MapStruct Mapper for Persistence layer.
 */
@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "unit_price", source = "unitPrice")
    ProductEntity toEntity(Product domain);

    @Mapping(target = "unitPrice", source = "unit_price")
    Product toDomain(ProductEntity entity);
}
