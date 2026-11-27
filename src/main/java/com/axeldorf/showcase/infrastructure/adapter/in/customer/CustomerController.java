package com.axeldorf.showcase.infrastructure.adapter.in.customer;

import com.axeldorf.showcase.application.customer.port.*;
import com.axeldorf.showcase.domain.model.Customer;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.axeldorf.showcase.infrastructure.adapter.in.customer.apidoc.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Customer.
 * <p>
 * Layer: Infrastructure (Input Adapter - Web)<br>
 * Feature: Customer<br>
 * Responsibilities: Handles incoming HTTP requests, orchestrates atomic Use Cases,
 * and maps Domain entities to/from Data Transfer Objects (DTOs).
 * </p>
 */
@RestController
@RequestMapping("/api/v1/customers")
@Tag(name = "Customer API", description = "Endpoints for managing Customer domain entities")
public class CustomerController {

    private final CreateCustomerUseCase createUseCase;
    private final GetCustomerByIdUseCase getByIdUseCase;
    private final GetAllCustomerUseCase getAllUseCase;
    private final UpdateCustomerUseCase updateUseCase;
    private final DeleteCustomerUseCase deleteUseCase;

    private final CustomerWebMapper mapper;

    public CustomerController(
            CreateCustomerUseCase createUseCase,
            GetCustomerByIdUseCase getByIdUseCase,
            GetAllCustomerUseCase getAllUseCase,
            UpdateCustomerUseCase updateUseCase,
            DeleteCustomerUseCase deleteUseCase,
            CustomerWebMapper mapper) {
        this.createUseCase = createUseCase;
        this.getByIdUseCase = getByIdUseCase;
        this.getAllUseCase = getAllUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.mapper = mapper;
    }


    @CreateCustomerDocumentation
    @PostMapping
    public ResponseEntity<CustomerResponseDto> create(@Valid @RequestBody CustomerRequestDto request) {
        Customer domainEntity = mapper.toDomain(request);
        Customer created = createUseCase.execute(domainEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(created));
    }

    @GetCustomerDocumentation
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> getById(@PathVariable Integer id) {
        Customer entity = getByIdUseCase.execute(id);
        return ResponseEntity.ok(mapper.toResponseDto(entity));
    }

    @GetAllCustomerDocumentation
    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAll() {
        List<CustomerResponseDto> list = getAllUseCase.execute().stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @UpdateCustomerDocumentation
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> update(@PathVariable Integer id, @Valid @RequestBody CustomerRequestDto request) {
        Customer domainEntity = mapper.toDomain(request);
        Customer updated = updateUseCase.execute(id, domainEntity);
        return ResponseEntity.ok(mapper.toResponseDto(updated));
    }

    @DeleteCustomerDocumentation
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}