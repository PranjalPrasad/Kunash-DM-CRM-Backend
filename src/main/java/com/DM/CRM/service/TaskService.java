package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.TaskCommentRequest;
import com.DM.CRM.dto.requestDto.TaskRequest;
import com.DM.CRM.dto.requestDto.TaskStatusRequest;
import com.DM.CRM.dto.requestDto.TaskUpdateRequest;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.dto.responseDto.TaskDetailResponse;
import com.DM.CRM.dto.responseDto.TaskLogResponse;
import com.DM.CRM.dto.responseDto.TaskResponse;
import com.DM.CRM.dto.responseDto.TaskStatsResponse;
import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskSource;
import com.DM.CRM.enums.TaskStatus;

public interface TaskService {

    /** due: overdue, today, week (next 7 days) or later. mine = true shows only the signed-in user's tasks. */
    PageResponse<TaskResponse> list(Long clientId, boolean mine, Long assigneeUserId, TaskStatus status, TaskPriority priority,
                                    TaskSource source, String due, String q, int page, int size);

    TaskStatsResponse stats(Long clientId);

    TaskDetailResponse get(Long id);

    TaskResponse create(TaskRequest request);

    TaskResponse update(Long id, TaskUpdateRequest request);

    TaskResponse changeStatus(Long id, TaskStatusRequest request);

    TaskLogResponse addComment(Long id, TaskCommentRequest request);
}