package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetAllCustomerUseCaseImpl Tests")
class GetAllCustomerUseCaseImplTest {

    @Mock
    private CustomerPort port;

    @InjectMocks
    private GetAllCustomerUseCaseImpl getAllUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when entities exist in repository")
        class WhenEntitiesExist {
            @Test
            @DisplayName("should return list of Customers")
            void shouldReturnListOfEntities() {
                // Given
                Customer entity = new Customer();
                when(port.findAll()).thenReturn(List.of(entity));

                // When
                List<Customer> result = getAllUseCase.execute();

                // Then
                assertThat(result).isNotEmpty().hasSize(1);
                verify(port, times(1)).findAll();
            }
        }

        @Nested
        @DisplayName("when repository is empty")
        class WhenRepositoryIsEmpty {
            @Test
            @DisplayName("should return empty list")
            void shouldReturnEmptyList() {
                // Given
                when(port.findAll()).thenReturn(Collections.emptyList());

                // When
                List<Customer> result = getAllUseCase.execute();

                // Then
                assertThat(result).isEmpty();
                verify(port, times(1)).findAll();
            }
        }
    }
}