package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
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
@DisplayName("CreateProductUseCaseImpl Tests")
class CreateProductUseCaseImplTest {

    @Mock
    private ProductPort port;

    @InjectMocks
    private CreateProductUseCaseImpl createUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when given Product is valid")
        class WhenGivenEntityIsValid {
            @Test
            @DisplayName("should create Product")
            void shouldCreateProduct() {
                // Given
                Product entity = new Product();
                when(port.save(any(Product.class))).thenReturn(entity);

                // When
                Product result = createUseCase.execute(entity);

                // Then
                assertThat(result).isNotNull();
                verify(port, times(1)).save(entity);
            }
        }

        @Nested
        @DisplayName("when given Product is undefined")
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