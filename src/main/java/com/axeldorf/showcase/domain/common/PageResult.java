package com.axeldorf.showcase.domain.common;

import java.util.List;

/**
 * Agnostic representation of a paginated list of domain models.
 */
public record PageResult<T>(
    List<T> content,
    int pageNumber,
    int pageSize,
    long totalElements,
    int totalPages,
    boolean isLast
) {
}
