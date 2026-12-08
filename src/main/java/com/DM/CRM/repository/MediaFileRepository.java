package com.DM.CRM.repository;
import com.DM.CRM.entity.MediaFile;
import com.DM.CRM.enums.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface MediaFileRepository extends JpaRepository<MediaFile, Long> {

    long countByFolderId(Long folderId);

    long countByClientIdAndMediaType(Long clientId, MediaType mediaType);

    long countByClientId(Long clientId);

    /** Always filtered by clientId. Never load client files with findById alone, then skip the access check. */
    List<MediaFile> findByClientIdAndIdIn(Long clientId, Collection<Long> ids);

    @Query("select coalesce(sum(m.sizeBytes), 0) from MediaFile m where m.clientId = :clientId")
    long sumSizeByClientId(@Param("clientId") Long clientId);

    /** Rows of [folderId, count] for the folder list. */
    @Query("select m.folderId, count(m) from MediaFile m where m.clientId = :clientId and m.folderId is not null group by m.folderId")
    List<Object[]> countPerFolder(@Param("clientId") Long clientId);

    @Query("select m from MediaFile m where m.clientId = :clientId "
            + "and (:folderId is null or m.folderId = :folderId) "
            + "and (:type is null or m.mediaType = :type) "
            + "and (:q is null or lower(m.name) like lower(concat('%', :q, '%')) "
            + "     or lower(coalesce(m.tags, '')) like lower(concat('%', :q, '%')))")
    Page<MediaFile> search(@Param("clientId") Long clientId,
                           @Param("folderId") Long folderId,
                           @Param("type") MediaType type,
                           @Param("q") String q,
                           Pageable pageable);
}
