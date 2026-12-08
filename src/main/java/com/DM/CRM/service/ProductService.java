package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.PriceChangeRequest;
import com.DM.CRM.dto.requestDto.ProductRequest;
import com.DM.CRM.dto.requestDto.ProductStatusRequest;
import com.DM.CRM.dto.requestDto.ProductUpdateRequest;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.dto.responseDto.ProductPriceHistoryResponse;
import com.DM.CRM.dto.responseDto.ProductResponse;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.ProductType;

import java.util.List;

public interface ProductService {

    PageResponse<ProductResponse> list(Long clientId, String q, Long categoryId, ProductType type,
                                       EntityStatus status, int page, int size);

    ProductResponse get(Long id);

    ProductResponse create(Long clientId, ProductRequest request);

    ProductResponse update(Long id, ProductUpdateRequest request);

    /** The golden-rule method: history, audit and PriceChangedEvent always happen together. */
    ProductResponse changePrice(Long id, PriceChangeRequest request);

    ProductResponse changeStatus(Long id, ProductStatusRequest request);

    ProductResponse archive(Long id);

    List<ProductPriceHistoryResponse> priceHistory(Long id);
}
