package com.axeldorf.showcase.infrastructure.adapter.out.customer;

import com.axeldorf.showcase.domain.model.Customer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CustomerAdapter Tests")
class CustomerAdapterTest {

    @Mock
    private CustomerRepository repository;

    @Mock
    private CustomerMapper mapper;

    @InjectMocks
    private CustomerAdapter adapter;

    @Nested
    @DisplayName("save")
    class Save {

        @Nested
        @DisplayName("when given Customer is valid")
        class WhenGivenEntityIsValid {
            @Test
            @DisplayName("should map to JPA entity, save, and return mapped domain entity")
            void shouldSaveAndReturnDomainEntity() {
                // Given
                Customer domainEntity = new Customer();
                CustomerEntity jpaEntity = new CustomerEntity();

                when(mapper.toEntity(domainEntity)).thenReturn(jpaEntity);
                when(repository.save(jpaEntity)).thenReturn(jpaEntity);
                when(mapper.toDomain(jpaEntity)).thenReturn(domainEntity);

                // When
                Customer result = adapter.save(domainEntity);

                // Then
                assertThat(result).isNotNull();
                verify(repository, times(1)).save(jpaEntity);
                verify(mapper, times(1)).toEntity(domainEntity);
                verify(mapper, times(1)).toDomain(jpaEntity);
            }
        }
    }

    @Nested
    @DisplayName("findById")
    class FindById {

        @Nested
        @DisplayName("when id exists in database")
        class WhenIdExists {
            @Test
            @DisplayName("should return mapped domain entity")
            void shouldReturnEntity() {
                // Given
                Integer id =1;
                CustomerEntity jpaEntity = new CustomerEntity();
                Customer domainEntity = new Customer();

                when(repository.findById(id)).thenReturn(Optional.of(jpaEntity));
                when(mapper.toDomain(jpaEntity)).thenReturn(domainEntity);

                // When
                Optional<Customer> result = adapter.findById(id);

                // Then
                assertThat(result).isPresent();
                verify(repository, times(1)).findById(id);
                verify(mapper, times(1)).toDomain(jpaEntity);
            }
        }

        @Nested
        @DisplayName("when id does not exist in database")
        class WhenIdDoesNotExist {
            @Test
            @DisplayName("should return empty optional")
            void shouldReturnEmpty() {
                // Given
                Integer id =1;
                when(repository.findById(id)).thenReturn(Optional.empty());

                // When
                Optional<Customer> result = adapter.findById(id);

                // Then
                assertThat(result).isEmpty();
                verify(repository, times(1)).findById(id);
                verify(mapper, never()).toDomain(any());
            }
        }
    }

    @Nested
    @DisplayName("findAll")
    class FindAll {

        @Nested
        @DisplayName("when entities exist")
        class WhenEntitiesExist {
            @Test
            @DisplayName("should return list of mapped domain entities")
            void shouldReturnListOfEntities() {
                // Given
                CustomerEntity jpaEntity = new CustomerEntity();
                Customer domainEntity = new Customer();

                when(repository.findAll()).thenReturn(List.of(jpaEntity));
                when(mapper.toDomain(jpaEntity)).thenReturn(domainEntity);

                // When
                List<Customer> result = adapter.findAll();

                // Then
                assertThat(result).isNotEmpty().hasSize(1);
                verify(repository, times(1)).findAll();
                verify(mapper, times(1)).toDomain(jpaEntity);
            }
        }
    }

    @Nested
    @DisplayName("deleteById")
    class DeleteById {

        @Nested
        @DisplayName("when called with an id")
        class WhenCalledWithAnId {
            @Test
            @DisplayName("should call repository to delete entity")
            void shouldDeleteEntity() {
                // Given
                Integer id =1;

                // When
                adapter.deleteById(id);

                // Then
                verify(repository, times(1)).deleteById(id);
            }
        }
    }
}