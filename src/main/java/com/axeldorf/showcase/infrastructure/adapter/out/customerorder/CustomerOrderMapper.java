package com.axeldorf.showcase.infrastructure.adapter.out.customerorder;

import com.axeldorf.showcase.domain.model.CustomerOrder;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Auto-generated MapStruct Mapper for Persistence layer.
 */
@Mapper(componentModel = "spring")
public interface CustomerOrderMapper {

    @Mapping(target = "customer_id", source = "customerId")
    @Mapping(target = "order_code", source = "orderCode")
    @Mapping(target = "total_amount", source = "totalAmount")
    @Mapping(target = "ordered_at", source = "orderedAt")
    CustomerOrderEntity toEntity(CustomerOrder domain);

    @Mapping(target = "customerId", source = "customer_id")
    @Mapping(target = "orderCode", source = "order_code")
    @Mapping(target = "totalAmount", source = "total_amount")
    @Mapping(target = "orderedAt", source = "ordered_at")
    CustomerOrder toDomain(CustomerOrderEntity entity);
}
