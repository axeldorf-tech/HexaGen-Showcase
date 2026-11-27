package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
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
@DisplayName("UpdateProductUseCaseImpl Tests")
class UpdateProductUseCaseImplTest {

    @Mock
    private ProductPort port;

    @InjectMocks
    private UpdateProductUseCaseImpl updateUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when given ID and Product are valid")
        class WhenGivenDataIsValid {
            @Test
            @DisplayName("should update Product")
            void shouldUpdateProduct() {
                // Given
                Integer id = 1;
                Product entity = new Product();
                when(port.findById(id)).thenReturn(Optional.of(entity));
                when(port.save(any(Product.class))).thenReturn(entity);

                // When
                Product result = updateUseCase.execute(id, entity);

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
                Product entity = new Product();

                // When & Then
                assertThatThrownBy(() -> updateUseCase.execute(null, entity))
                        .isInstanceOf(UndefinedIdException.class);

                verify(port, never()).findById(any());
                verify(port, never()).save(any());
            }
        }

        @Nested
        @DisplayName("when given Product is undefined")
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
                Product entity = new Product();
                when(port.findById(id)).thenReturn(Optional.empty());

                // When & Then
                assertThatThrownBy(() -> updateUseCase.execute(id, entity))
                        .isInstanceOf(ResourceNotFoundException.class);

                verify(port, never()).save(any());
            }
        }
    }
}