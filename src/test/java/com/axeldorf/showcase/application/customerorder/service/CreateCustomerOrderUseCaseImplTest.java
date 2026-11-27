package com.axeldorf.showcase.application.customerorder.service;

import com.axeldorf.showcase.domain.model.CustomerOrder;
import com.axeldorf.showcase.domain.port.CustomerOrderPort;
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
@DisplayName("CreateCustomerOrderUseCaseImpl Tests")
class CreateCustomerOrderUseCaseImplTest {

    @Mock
    private CustomerOrderPort port;

    @InjectMocks
    private CreateCustomerOrderUseCaseImpl createUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when given CustomerOrder is valid")
        class WhenGivenEntityIsValid {
            @Test
            @DisplayName("should create CustomerOrder")
            void shouldCreateCustomerOrder() {
                // Given
                CustomerOrder entity = new CustomerOrder();
                when(port.save(any(CustomerOrder.class))).thenReturn(entity);

                // When
                CustomerOrder result = createUseCase.execute(entity);

                // Then
                assertThat(result).isNotNull();
                verify(port, times(1)).save(entity);
            }
        }

        @Nested
        @DisplayName("when given CustomerOrder is undefined")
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