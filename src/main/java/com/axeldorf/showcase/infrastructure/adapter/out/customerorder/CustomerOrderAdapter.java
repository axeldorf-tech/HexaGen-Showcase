package com.axeldorf.showcase.infrastructure.adapter.out.customerorder;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence Adapter for CustomerOrder.
 * <p>
 * Layer: Infrastructure (Output Adapter - Persistence)<br>
 * Feature: CustomerOrder<br>
 * Responsibilities: Implements the outbound port {@link CustomerOrderPort},
 * bridging the Domain model and the Spring Data JPA Repository via an isolated Mapper.
 * </p>
 */
@Component
public class CustomerOrderAdapter implements CustomerOrderPort {

    private final CustomerOrderRepository repository;
    private final CustomerOrderMapper mapper;

    /**
     * Constructs the adapter with required dependencies.
     *
     * @param repository the Spring Data JPA repository for entity persistence
     * @param mapper     the assembler for translating between Domain models and JPA entities
     */
    public CustomerOrderAdapter(CustomerOrderRepository repository, CustomerOrderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Persists the given Domain entity to the database.
     *
     * @param domain the Domain model representing the CustomerOrder to save
     * @return the saved Domain model with its assigned identifier
     */
    @Override
    public CustomerOrder save(CustomerOrder domain) {
        CustomerOrderEntity entity = mapper.toEntity(domain);
        CustomerOrderEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    /**
     * Retrieves a Domain entity by its unique identifier.
     *
     * @param id the unique identifier of the CustomerOrder
     * @return an {@link Optional} containing the mapped Domain entity if found
     */
    @Override
    public Optional<CustomerOrder> findById(Integer id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    /**
     * Retrieves all entities from the database.
     *
     * @return a list of mapped Domain entities representing all CustomerOrder records
     */
    @Override
    public List<CustomerOrder> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Deletes the entity with the specified identifier from the database.
     *
     * @param id the unique identifier of the CustomerOrder to delete
     */
    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}