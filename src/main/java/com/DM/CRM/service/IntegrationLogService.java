package com.DM.CRM.service;

import com.DM.CRM.enums.IntegrationLogStatus;
import com.DM.CRM.enums.Platform;

/**
 * Writes one line of the integration log. Runs in its OWN transaction, so the line is kept even when
 * the calling method fails and rolls back. clientId may be null (for example a bad webhook signature).
 */
public interface IntegrationLogService {

    void record(Long clientId, Platform platform, String event, IntegrationLogStatus status, String message);
}
