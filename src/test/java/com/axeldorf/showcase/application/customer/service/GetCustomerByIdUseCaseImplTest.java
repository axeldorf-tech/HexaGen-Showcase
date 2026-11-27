package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetCustomerByIdUseCaseImpl Tests")
class GetCustomerByIdUseCaseImplTest {

    @Mock
    private CustomerPort port;

    @InjectMocks
    private GetCustomerByIdUseCaseImpl getByIdUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when id is valid and entity exists")
        class WhenIdIsValidAndEntityExists {
            @Test
            @DisplayName("should return Customer")
            void shouldReturnEntity() {
                // Given
                Integer id = 1;
                Customer entity = new Customer();
                when(port.findById(id)).thenReturn(Optional.of(entity));

                // When
                Customer result = getByIdUseCase.execute(id);

                // Then
                assertThat(result).isNotNull();
                verify(port, times(1)).findById(id);
            }
        }

        @Nested
        @DisplayName("when id is undefined")
        class WhenIdIsUndefined {
            @Test
            @DisplayName("should throw UndefinedIdException")
            void shouldThrowUndefinedIdException() {
                // When & Then
                assertThatThrownBy(() -> getByIdUseCase.execute(null))
                        .isInstanceOf(UndefinedIdException.class);

                verify(port, never()).findById(any());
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
                assertThatThrownBy(() -> getByIdUseCase.execute(id))
                        .isInstanceOf(ResourceNotFoundException.class);

                verify(port, times(1)).findById(id);
            }
        }
    }
}