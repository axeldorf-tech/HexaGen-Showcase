package com.axeldorf.showcase.application.customer.service;

import com.axeldorf.showcase.domain.model.Customer;
import com.axeldorf.showcase.domain.port.CustomerPort;
import com.axeldorf.showcase.domain.exception.UndefinedEntityException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateCustomerUseCaseImpl Tests")
class CreateCustomerUseCaseImplTest {

    @Mock
    private CustomerPort port;

    @InjectMocks
    private CreateCustomerUseCaseImpl createUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when given Customer is valid")
        class WhenGivenEntityIsValid {
            @Test
            @DisplayName("should create Customer")
            void shouldCreateCustomer() {
                // Given
                Customer entity = new Customer();
                when(port.save(any(Customer.class))).thenReturn(entity);

                // When
                Customer result = createUseCase.execute(entity);

                // Then
                assertThat(result).isNotNull();
                verify(port, times(1)).save(entity);
            }
        }

        @Nested
        @DisplayName("when given Customer is undefined")
        class WhenGivenEntityIsUndefined {
            @Test
            @DisplayName("should throw exception")
            void shouldThrowException() {
                // When & Then
                assertThatThrownBy(() -> createUseCase.execute(null))
                        .isInstanceOf(UndefinedEntityException.class);

                verify(port, never()).save(any());
            }
        }
    }
}