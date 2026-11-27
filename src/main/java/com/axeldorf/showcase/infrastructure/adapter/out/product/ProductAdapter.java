package com.axeldorf.showcase.infrastructure.adapter.out.product;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Persistence Adapter for Product.
 * <p>
 * Layer: Infrastructure (Output Adapter - Persistence)<br>
 * Feature: Product<br>
 * Responsibilities: Implements the outbound port {@link ProductPort},
 * bridging the Domain model and the Spring Data JPA Repository via an isolated Mapper.
 * </p>
 */
@Component
public class ProductAdapter implements ProductPort {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    /**
     * Constructs the adapter with required dependencies.
     *
     * @param repository the Spring Data JPA repository for entity persistence
     * @param mapper     the assembler for translating between Domain models and JPA entities
     */
    public ProductAdapter(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    /**
     * Persists the given Domain entity to the database.
     *
     * @param domain the Domain model representing the Product to save
     * @return the saved Domain model with its assigned identifier
     */
    @Override
    public Product save(Product domain) {
        ProductEntity entity = mapper.toEntity(domain);
        ProductEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    /**
     * Retrieves a Domain entity by its unique identifier.
     *
     * @param id the unique identifier of the Product
     * @return an {@link Optional} containing the mapped Domain entity if found
     */
    @Override
    public Optional<Product> findById(Integer id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    /**
     * Retrieves all entities from the database.
     *
     * @return a list of mapped Domain entities representing all Product records
     */
    @Override
    public List<Product> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Deletes the entity with the specified identifier from the database.
     *
     * @param id the unique identifier of the Product to delete
     */
    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}