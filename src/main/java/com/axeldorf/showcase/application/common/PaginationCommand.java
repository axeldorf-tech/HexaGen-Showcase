package com.axeldorf.showcase.application.common;


/**
 * Command record for pagination requests.
 * Agnostic representation of requested page size, number, and sorting parameters.
 */
public record PaginationCommand(
    int page,
    int size,
    String sortBy,
    String sortDirection
) {
}
