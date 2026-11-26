package com.axeldorf.showcase.infrastructure.adapter.in.customer;

import com.axeldorf.showcase.domain.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerWebMapper {

    @Mapping(target = "id", ignore = true)
    Customer toDomain(CustomerRequestDto dto);

    CustomerResponseDto toResponseDto(Customer domain);
}
