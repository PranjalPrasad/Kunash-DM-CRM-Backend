package com.DM.CRM.repository;

import com.DM.CRM.entity.CreativeVersionMedia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface CreativeVersionMediaRepository extends JpaRepository<CreativeVersionMedia, Long> {

    List<CreativeVersionMedia> findByCreativeVersionIdInOrderBySortOrderAsc(Collection<Long> versionIds);

    boolean existsByCreativeVersionId(Long versionId);

    /** Media library: a file used in any creative version must not be deleted. */
    boolean existsByMediaFileId(Long mediaFileId);
}