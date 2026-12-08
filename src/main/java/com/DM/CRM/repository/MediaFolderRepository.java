package com.DM.CRM.repository;
import com.DM.CRM.entity.MediaFolder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface MediaFolderRepository extends JpaRepository<MediaFolder, Long> {

    List<MediaFolder> findByClientIdOrderByNameAsc(Long clientId);

    List<MediaFolder> findByIdIn(Collection<Long> ids);

    boolean existsByClientIdAndNameIgnoreCase(Long clientId, String name);

    boolean existsByClientIdAndNameIgnoreCaseAndIdNot(Long clientId, String name, Long id);
}
