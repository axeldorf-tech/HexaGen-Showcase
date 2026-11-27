package com.axeldorf.showcase.infrastructure.adapter.out.customer;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence Adapter for Customer.
 * <p>
 * Layer: Infrastructure (Output Adapter - Persistence)<br>
 * Feature: Customer<br>
 * Responsibilities: Implements the outbound port {@link CustomerPort},
 * bridging the Domain model and the Spring Data JPA Repository via an isolated Mapper.
 * </p>
 */
@Component
public class CustomerAdapter implements CustomerPort {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    /**
     * Constructs the adapter with required dependencies.
     *
     * @param repository the Spring Data JPA repository for entity persistence
     * @param mapper     the assembler for translating between Domain models and JPA entities
     */
    public CustomerAdapter(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Persists the given Domain entity to the database.
     *
     * @param domain the Domain model representing the Customer to save
     * @return the saved Domain model with its assigned identifier
     */
    @Override
    public Customer save(Customer domain) {
        CustomerEntity entity = mapper.toEntity(domain);
        CustomerEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    /**
     * Retrieves a Domain entity by its unique identifier.
     *
     * @param id the unique identifier of the Customer
     * @return an {@link Optional} containing the mapped Domain entity if found
     */
    @Override
    public Optional<Customer> findById(Integer id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    /**
     * Retrieves all entities from the database.
     *
     * @return a list of mapped Domain entities representing all Customer records
     */
    @Override
    public List<Customer> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Deletes the entity with the specified identifier from the database.
     *
     * @param id the unique identifier of the Customer to delete
     */
    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}