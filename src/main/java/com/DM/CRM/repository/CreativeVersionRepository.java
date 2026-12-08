package com.DM.CRM.repository;

import com.DM.CRM.entity.CreativeVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CreativeVersionRepository extends JpaRepository<CreativeVersion, Long> {

    List<CreativeVersion> findByCreativeIdOrderByVersionNoDesc(Long creativeId);

    Optional<CreativeVersion> findByCreativeIdAndVersionNo(Long creativeId, int versionNo);

    /** The current version row of each creative in the list (one query for the whole page). */
    @Query("select v from CreativeVersion v where v.creativeId in :creativeIds "
            + "and v.versionNo = (select c.currentVersion from Creative c where c.id = v.creativeId)")
    List<CreativeVersion> findCurrentVersions(@Param("creativeIds") Collection<Long> creativeIds);
}