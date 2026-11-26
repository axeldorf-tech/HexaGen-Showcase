package com.axeldorf.showcase.infrastructure.adapter.in.product;

import com.axeldorf.showcase.domain.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductWebMapper {

    @Mapping(target = "id", ignore = true)
    Product toDomain(ProductRequestDto dto);

    ProductResponseDto toResponseDto(Product domain);
}
