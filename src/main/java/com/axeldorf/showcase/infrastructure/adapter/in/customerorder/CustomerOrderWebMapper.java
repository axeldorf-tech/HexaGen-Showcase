package com.axeldorf.showcase.infrastructure.adapter.in.customerorder;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerOrderWebMapper {

    @Mapping(target = "id", ignore = true)
    CustomerOrder toDomain(CustomerOrderRequestDto dto);

    CustomerOrderResponseDto toResponseDto(CustomerOrder domain);
}
