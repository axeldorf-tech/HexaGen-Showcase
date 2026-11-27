package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import com.axeldorf.showcase.domain.exception.UndefinedIdException;
import com.axeldorf.showcase.domain.exception.ResourceNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateCustomerUseCaseImpl Tests")
class UpdateCustomerUseCaseImplTest {

    @Mock
    private CustomerPort port;

    @InjectMocks
    private UpdateCustomerUseCaseImpl updateUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when given ID and Customer are valid")
        class WhenGivenDataIsValid {
            @Test
            @DisplayName("should update Customer")
            void shouldUpdateCustomer() {
                // Given
                Integer id = 1;
                Customer entity = new Customer();
                when(port.findById(id)).thenReturn(Optional.of(entity));
                when(port.save(any(Customer.class))).thenReturn(entity);

                // When
                Customer result = updateUseCase.execute(id, entity);

                // Then
                assertThat(result).isNotNull();
                verify(port, times(1)).save(entity);
            }
        }

        @Nested
        @DisplayName("when given ID is undefined")
        class WhenGivenIdIsUndefined {
            @Test
            @DisplayName("should throw exception")
            void shouldThrowException() {
                // Given
                Customer entity = new Customer();

                // When & Then
                assertThatThrownBy(() -> updateUseCase.execute(null, entity))
                        .isInstanceOf(UndefinedIdException.class);

                verify(port, never()).findById(any());
                verify(port, never()).save(any());
            }
        }

        @Nested
        @DisplayName("when given Customer is undefined")
        class WhenGivenEntityIsUndefined {
            @Test
            @DisplayName("should throw exception")
            void shouldThrowException() {
                // Given
                Integer id = 1;

                // When & Then
                assertThatThrownBy(() -> updateUseCase.execute(id, null))
                        .isInstanceOf(UndefinedEntityException.class);

                verify(port, never()).findById(any());
                verify(port, never()).save(any());
            }
        }

        @Nested
        @DisplayName("when given ID does not exist")
        class WhenGivenIdDoesNotExist {
            @Test
            @DisplayName("should throw exception")
            void shouldThrowException() {
                // Given
                Integer id = 1;
                Customer entity = new Customer();
                when(port.findById(id)).thenReturn(Optional.empty());

                // When & Then
                assertThatThrownBy(() -> updateUseCase.execute(id, entity))
                        .isInstanceOf(ResourceNotFoundException.class);

                verify(port, never()).save(any());
            }
        }
    }
}