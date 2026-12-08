package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.CategoryRequest;
import com.DM.CRM.dto.responseDto.CategoryResponse;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> list(Long clientId);

    CategoryResponse create(Long clientId, CategoryRequest request);

    CategoryResponse update(Long id, CategoryRequest request);

    void delete(Long id);
}
