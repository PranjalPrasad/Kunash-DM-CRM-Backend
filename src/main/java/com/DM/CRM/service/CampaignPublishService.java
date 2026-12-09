package com.DM.CRM.service;

import com.DM.CRM.dto.responseDto.CampaignResponse;

/**
 * Step 12: the campaign goes live, stops and ends.
 * Golden rule: publish and resume check again that EVERY linked creative is Approved,
 * so a creative that became Outdated after a price change blocks the campaign until it is approved again.
 * META campaigns call the ad platform through MetaProvider. Other platforms are launched by hand on the platform
 * and the CRM only records the status.
 */
public interface CampaignPublishService {

    /** Approved or Scheduled to Active. */
    CampaignResponse publish(Long id);

    /** Active to Paused. */
    CampaignResponse pause(Long id);

    /** Paused to Active. */
    CampaignResponse resume(Long id);

    /** Active or Paused to Completed. A live Meta campaign is paused on Meta first. */
    CampaignResponse complete(Long id);
}
