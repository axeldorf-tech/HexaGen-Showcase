package com.axeldorf.showcase.infrastructure.adapter.out.customer;

import com.axeldorf.showcase.domain.model.Customer;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Auto-generated MapStruct Mapper for Persistence layer.
 */
@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "full_name", source = "fullName")
    @Mapping(target = "created_at", source = "createdAt")
    CustomerEntity toEntity(Customer domain);

    @Mapping(target = "fullName", source = "full_name")
    @Mapping(target = "createdAt", source = "created_at")
    Customer toDomain(CustomerEntity entity);
}
