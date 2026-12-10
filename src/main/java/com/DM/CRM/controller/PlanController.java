package com.DM.CRM.controller;

import com.DM.CRM.dto.requestDto.PlanRequest;
import com.DM.CRM.dto.requestDto.PlanUpdateRequest;
import com.DM.CRM.dto.responseDto.ApiResponse;
import com.DM.CRM.dto.responseDto.PlanPriceResponse;
import com.DM.CRM.dto.responseDto.PlanResponse;
import com.DM.CRM.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Step 14 endpoints: agency plans. Controller only validates and calls one service method. */
@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER','MANAGER','ACCOUNTANT')")
    public ApiResponse<List<PlanResponse>> list(@RequestParam(defaultValue = "false") boolean includeInactive) {
        return ApiResponse.success(planService.list(includeInactive));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER','MANAGER','ACCOUNTANT')")
    public ApiResponse<PlanResponse> get(@PathVariable Long id) {
        return ApiResponse.success(planService.get(id));
    }

    @GetMapping("/{id}/price-history")
    @PreAuthorize("hasAnyRole('OWNER','MANAGER','ACCOUNTANT')")
    public ApiResponse<List<PlanPriceResponse>> priceHistory(@PathVariable Long id) {
        return ApiResponse.success(planService.priceHistory(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('OWNER')")
    public ApiResponse<PlanResponse> create(@Valid @RequestBody PlanRequest request) {
        return ApiResponse.success(planService.create(request), "Plan created");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ApiResponse<PlanResponse> update(@PathVariable Long id, @Valid @RequestBody PlanUpdateRequest request) {
        return ApiResponse.success(planService.update(id, request), "Plan updated");
    }
}
