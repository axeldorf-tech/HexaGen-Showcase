package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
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

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DeleteCustomerOrderUseCaseImpl Tests")
class DeleteCustomerOrderUseCaseImplTest {

    @Mock
    private CustomerOrderPort port;

    @InjectMocks
    private DeleteCustomerOrderUseCaseImpl deleteUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when id is valid and entity exists")
        class WhenIdIsValidAndEntityExists {
            @Test
            @DisplayName("should delete CustomerOrder")
            void shouldDeleteEntity() {
                // Given
                Integer id = 1;
                CustomerOrder entity = new CustomerOrder();
                when(port.findById(id)).thenReturn(Optional.of(entity));

                // When
                deleteUseCase.execute(id);

                // Then
                verify(port, times(1)).findById(id);
                verify(port, times(1)).deleteById(id);
            }
        }

        @Nested
        @DisplayName("when id is undefined")
        class WhenIdIsUndefined {
            @Test
            @DisplayName("should throw UndefinedIdException")
            void shouldThrowUndefinedIdException() {
                // When & Then
                assertThatThrownBy(() -> deleteUseCase.execute(null))
                        .isInstanceOf(UndefinedIdException.class);

                verify(port, never()).findById(any());
                verify(port, never()).deleteById(any());
            }
        }

        @Nested
        @DisplayName("when id is valid but entity does not exist")
        class WhenEntityDoesNotExist {
            @Test
            @DisplayName("should throw ResourceNotFoundException")
            void shouldThrowResourceNotFoundException() {
                // Given
                Integer id = 1;
                when(port.findById(id)).thenReturn(Optional.empty());

                // When & Then
                assertThatThrownBy(() -> deleteUseCase.execute(id))
                        .isInstanceOf(ResourceNotFoundException.class);

                verify(port, times(1)).findById(id);
                verify(port, never()).deleteById(any());
            }
        }
    }
}