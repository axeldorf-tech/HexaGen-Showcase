package com.axeldorf.showcase.application.product.service;

import com.axeldorf.showcase.domain.model.Product;
import com.axeldorf.showcase.domain.port.ProductPort;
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
@DisplayName("DeleteProductUseCaseImpl Tests")
class DeleteProductUseCaseImplTest {

    @Mock
    private ProductPort port;

    @InjectMocks
    private DeleteProductUseCaseImpl deleteUseCase;

    @Nested
    @DisplayName("execute use case")
    class ExecuteUseCase {

        @Nested
        @DisplayName("when id is valid and entity exists")
        class WhenIdIsValidAndEntityExists {
            @Test
            @DisplayName("should delete Product")
            void shouldDeleteEntity() {
                // Given
                Integer id = 1;
                Product entity = new Product();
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