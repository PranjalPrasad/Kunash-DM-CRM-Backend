package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.AddonRequest;
import com.DM.CRM.dto.responseDto.AddonResponse;

import java.util.List;

/** Step 14: add-ons the agency sells on top of a plan. */
public interface AddonService {

    List<AddonResponse> list(boolean includeInactive);

    AddonResponse create(AddonRequest request);

    AddonResponse update(Long id, AddonRequest request);
}
