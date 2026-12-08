package com.DM.CRM.repository;

import com.DM.CRM.entity.Task;
import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskSource;
import com.DM.CRM.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    /** An open task of the same kind for the same item: used so a second price change does not create a duplicate task. */
    Optional<Task> findFirstByRelatedTypeAndRelatedIdAndSourceAndStatusNotOrderByIdDesc(
            TaskRelatedType relatedType, Long relatedId, TaskSource source, TaskStatus status);

    /**
     * allClients = true for the Owner (ids is ignored). Everybody else passes the client ids they may open
     * (never an empty list: pass List.of(-1L)). Sorted like the Tasks screen: open first, earliest due date,
     * then Urgent before Low. The Pageable must carry no sort.
     */
    @Query("select t from Task t where (:allClients = true or t.clientId in :ids) "
            + "and (:clientId is null or t.clientId = :clientId) "
            + "and (:assigneeId is null or t.assigneeUserId = :assigneeId) "
            + "and (:status is null or t.status = :status) "
            + "and (:priority is null or t.priority = :priority) "
            + "and (:source is null or t.source = :source) "
            + "and (:dueFrom is null or t.dueDate >= :dueFrom) "
            + "and (:dueTo is null or t.dueDate <= :dueTo) "
            + "and (:openOnly = false or t.status <> com.DM.CRM.enums.TaskStatus.DONE) "
            + "and (:q is null or lower(t.title) like lower(concat('%', :q, '%'))) "
            + "order by case when t.status = com.DM.CRM.enums.TaskStatus.DONE then 1 else 0 end, t.dueDate asc, "
            + "case t.priority when com.DM.CRM.enums.TaskPriority.URGENT then 0 "
            + "when com.DM.CRM.enums.TaskPriority.HIGH then 1 when com.DM.CRM.enums.TaskPriority.MEDIUM then 2 else 3 end, "
            + "t.id desc")
    Page<Task> search(@Param("allClients") boolean allClients,
                      @Param("ids") Collection<Long> ids,
                      @Param("clientId") Long clientId,
                      @Param("assigneeId") Long assigneeId,
                      @Param("status") TaskStatus status,
                      @Param("priority") TaskPriority priority,
                      @Param("source") TaskSource source,
                      @Param("dueFrom") LocalDate dueFrom,
                      @Param("dueTo") LocalDate dueTo,
                      @Param("openOnly") boolean openOnly,
                      @Param("q") String q,
                      Pageable pageable);

    /** Counts for the cards on top of the Tasks screen. */
    @Query("select count(t) from Task t where (:allClients = true or t.clientId in :ids) "
            + "and (:status is null or t.status = :status) "
            + "and (:dueFrom is null or t.dueDate >= :dueFrom) "
            + "and (:dueTo is null or t.dueDate <= :dueTo) "
            + "and (:openOnly = false or t.status <> com.DM.CRM.enums.TaskStatus.DONE)")
    long countFor(@Param("allClients") boolean allClients,
                  @Param("ids") Collection<Long> ids,
                  @Param("status") TaskStatus status,
                  @Param("dueFrom") LocalDate dueFrom,
                  @Param("dueTo") LocalDate dueTo,
                  @Param("openOnly") boolean openOnly);
}