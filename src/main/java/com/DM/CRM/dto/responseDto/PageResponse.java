package com.DM.CRM.dto.responseDto;

import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Page of DTOs. page starts at 0.
 */
public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages, boolean last) {

    /** Use when the DTO list is already built from the page content. */
    public static <T> PageResponse<T> of(List<T> content, Page<?> page) {
        return new PageResponse<>(content, page.getNumber(), page.getSize(), page.getTotalElements(),
                page.getTotalPages(), page.isLast());
    }
}
