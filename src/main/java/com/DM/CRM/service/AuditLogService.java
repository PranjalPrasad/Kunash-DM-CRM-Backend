package com.DM.CRM.service;


import com.DM.CRM.dto.requestDto.AuditLogRequest;
import com.DM.CRM.dto.responseDto.AuditLogResponse;
import com.DM.CRM.dto.responseDto.AuditVerifyResponse;
import com.DM.CRM.dto.responseDto.PageResponse;

/**
 * Owner-only reading side of the audit log. There is no update and no delete method.
 */
public interface AuditLogService {

    PageResponse<AuditLogResponse> list(AuditLogRequest filter);

    AuditVerifyResponse verify();
}
