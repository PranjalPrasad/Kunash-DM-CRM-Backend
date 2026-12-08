package com.DM.CRM.mapper;

import com.DM.CRM.dto.responseDto.TaskLogResponse;
import com.DM.CRM.dto.responseDto.TaskResponse;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.Creative;
import com.DM.CRM.entity.Task;
import com.DM.CRM.entity.TaskLog;
import com.DM.CRM.entity.User;
import com.DM.CRM.enums.TaskLogKind;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskStatus;
import com.DM.CRM.repository.ClientRepository;
import com.DM.CRM.repository.CreativeRepository;
import com.DM.CRM.repository.UserRepository;
import com.DM.CRM.util.DateTimeUtil;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Entity to response, written by hand, for tasks and task logs.
 * One query per kind of data (clients, users, creatives) for a whole list.
 */
@Component
public class TaskMapper {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final CreativeRepository creativeRepository;

    public TaskMapper(ClientRepository clientRepository, UserRepository userRepository, CreativeRepository creativeRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
        this.creativeRepository = creativeRepository;
    }

    public TaskResponse toResponse(Task task) {
        return toResponses(List.of(task)).get(0);
    }

    public List<TaskResponse> toResponses(List<Task> tasks) {
        Set<Long> clientIds = new HashSet<>();
        Set<Long> userIds = new HashSet<>();
        Set<Long> creativeIds = new HashSet<>();
        for (Task task : tasks) {
            clientIds.add(task.getClientId());
            if (task.getAssigneeUserId() != null) {
                userIds.add(task.getAssigneeUserId());
            }
            if (task.getRelatedType() == TaskRelatedType.CREATIVE && task.getRelatedId() != null) {
                creativeIds.add(task.getRelatedId());
            }
        }
        Map<Long, String> clientNames = new HashMap<>();
        if (!clientIds.isEmpty()) {
            for (Client client : clientRepository.findAllById(clientIds)) {
                clientNames.put(client.getId(), client.getName());
            }
        }
        Map<Long, String> userNames = userNames(userIds);
        Map<Long, String> creativeTitles = new HashMap<>();
        if (!creativeIds.isEmpty()) {
            for (Creative creative : creativeRepository.findAllById(creativeIds)) {
                creativeTitles.put(creative.getId(), creative.getTitle());
            }
        }
        LocalDate today = DateTimeUtil.today();
        List<TaskResponse> result = new ArrayList<>();
        for (Task task : tasks) {
            boolean open = task.getStatus() != TaskStatus.DONE;
            result.add(new TaskResponse(
                    task.getId(),
                    task.getClientId(),
                    clientNames.get(task.getClientId()),
                    task.getTitle(),
                    task.getDescription(),
                    task.getAssigneeUserId(),
                    task.getAssigneeUserId() == null ? "Unassigned" : userNames.getOrDefault(task.getAssigneeUserId(), "Unknown"),
                    task.getPriority(),
                    task.getPriority().getLabel(),
                    task.getDueDate(),
                    open && task.getDueDate().isBefore(today),
                    open && task.getDueDate().isEqual(today),
                    task.getStatus(),
                    task.getStatus().getLabel(),
                    task.getSource(),
                    task.getSource().getLabel(),
                    task.getRelatedType(),
                    task.getRelatedId(),
                    relatedLabel(task, creativeTitles),
                    task.getCompletedAt(),
                    task.getCreatedAt(),
                    task.getUpdatedAt()));
        }
        return result;
    }

    public List<TaskLogResponse> toLogResponses(List<TaskLog> logs) {
        Set<Long> userIds = new HashSet<>();
        for (TaskLog log : logs) {
            if (log.getKind() != TaskLogKind.SYSTEM && log.getCreatedBy() != null) {
                userIds.add(log.getCreatedBy());
            }
        }
        Map<Long, String> names = userNames(userIds);
        List<TaskLogResponse> result = new ArrayList<>();
        for (TaskLog log : logs) {
            boolean system = log.getKind() == TaskLogKind.SYSTEM || log.getCreatedBy() == null;
            result.add(new TaskLogResponse(
                    log.getId(),
                    log.getKind(),
                    log.getText(),
                    system ? null : log.getCreatedBy(),
                    system ? "System" : names.getOrDefault(log.getCreatedBy(), "Unknown"),
                    log.getCreatedAt()));
        }
        return result;
    }

    private Map<Long, String> userNames(Set<Long> userIds) {
        Map<Long, String> names = new HashMap<>();
        if (!userIds.isEmpty()) {
            for (User user : userRepository.findAllById(userIds)) {
                names.put(user.getId(), user.getFullName());
            }
        }
        return names;
    }

    private String relatedLabel(Task task, Map<Long, String> creativeTitles) {
        if (task.getRelatedType() == null || task.getRelatedId() == null) {
            return null;
        }
        if (task.getRelatedType() == TaskRelatedType.CREATIVE && creativeTitles.containsKey(task.getRelatedId())) {
            return "Creative: " + creativeTitles.get(task.getRelatedId());
        }
        return task.getRelatedType().getLabel() + " #" + task.getRelatedId();
    }
}