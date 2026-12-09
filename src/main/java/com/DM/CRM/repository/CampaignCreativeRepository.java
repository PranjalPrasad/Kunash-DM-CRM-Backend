package com.DM.CRM.repository;

import com.DM.CRM.entity.CampaignCreative;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface CampaignCreativeRepository extends JpaRepository<CampaignCreative, Long> {

    List<CampaignCreative> findByCampaignId(Long campaignId);

    void deleteByCampaignIdAndCreativeIdIn(Long campaignId, Collection<Long> creativeIds);

    /** Rows of [campaignId, count] for a list of campaigns (one query for the whole page). */
    @Query("select cc.campaignId, count(cc) from CampaignCreative cc where cc.campaignId in :ids group by cc.campaignId")
    List<Object[]> countPerCampaign(@Param("ids") Collection<Long> ids);
}
