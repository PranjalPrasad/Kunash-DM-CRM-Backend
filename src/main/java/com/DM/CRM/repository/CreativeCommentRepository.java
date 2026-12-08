package com.DM.CRM.repository;

import com.DM.CRM.entity.CreativeComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CreativeCommentRepository extends JpaRepository<CreativeComment, Long> {

    List<CreativeComment> findByCreativeIdOrderByIdDesc(Long creativeId);
}