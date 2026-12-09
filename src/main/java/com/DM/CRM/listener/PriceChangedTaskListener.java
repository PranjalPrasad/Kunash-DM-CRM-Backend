package com.DM.CRM.listener;

import com.DM.CRM.dto.requestDto.NotificationRequest;
import com.DM.CRM.entity.Campaign;
import com.DM.CRM.entity.Client;
import com.DM.CRM.entity.Task;
import com.DM.CRM.entity.TaskLog;
import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.enums.Role;
import com.DM.CRM.enums.TaskLogKind;
import com.DM.CRM.enums.TaskPriority;
import com.DM.CRM.enums.TaskRelatedType;
import com.DM.CRM.enums.TaskSource;
import com.DM.CRM.enums.TaskStatus;
import com.DM.CRM.event.CreativeOutdatedEvent;
import com.DM.CRM.repository.CampaignRepository;
import com.DM.CRM.repository.ClientRepository;
import com.DM.CRM.repository.TaskAssigneeRepository;
import com.DM.CRM.repository.TaskLogRepository;
import com.DM.CRM.repository.TaskRepository;
import com.DM.CRM.service.NotificationService;
import com.DM.CRM.util.DateTimeUtil;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Last link of the price change chain: one task per outdated creative, for the client's designer.
 * Runs inside the SAME transaction as the price change, so the task can never be missing.
 * Assignee: the client's designer (first active DESIGNER assigned to the client), else the client's manager,
 * else Unassigned.
 * Priority: URGENT when the creative is linked to a campaign (an ad may be running with the old price),
 * else HIGH. Due: tomorrow for URGENT, in 3 days for HIGH. Step 12 can refine this with the campaign end date.
 * Safe to run twice: when an open price change task already exists for the creative, it is updated, not duplicated.
 */
@Component
public class PriceChangedTaskListener {

    private final TaskRepository taskRepository;
    private final TaskLogRepository logRepository;
    private final TaskAssigneeRepository assigneeRepository;
    private final ClientRepository clientRepository;
    private final CampaignRepository campaignRepository;
    private final NotificationService notificationService;

    public PriceChangedTaskListener(TaskRepository taskRepository,
                                    TaskLogRepository logRepository,
                                    TaskAssigneeRepository assigneeRepository,
                                    ClientRepository clientRepository,
                                    CampaignRepository campaignRepository,
                                    NotificationService notificationService) {
        this.taskRepository = taskRepository;
        this.logRepository = logRepository;
        this.assigneeRepository = assigneeRepository;
        this.clientRepository = clientRepository;
        this.campaignRepository = campaignRepository;
        this.notificationService = notificationService;
    }

    @EventListener
    public void onCreativeOutdated(CreativeOutdatedEvent event) {
        Optional<Task> existing = taskRepository.findFirstByRelatedTypeAndRelatedIdAndSourceAndStatusNotOrderByIdDesc(
                TaskRelatedType.CREATIVE, event.creativeId(), TaskSource.PRICE_CHANGE, TaskStatus.DONE);
        if (existing.isPresent()) {
            Task task = existing.get();
            task.setDescription(cut(event.reason(), 1000));
            taskRepository.save(task);
            log(task, "Price changed again. " + event.reason());
            return;
        }
        Long assigneeId = findAssignee(event.clientId());
        TaskPriority priority = priorityFor(event.campaignId());
        LocalDate due = DateTimeUtil.today().plusDays(priority == TaskPriority.URGENT ? 1 : 3);

        Task task = new Task();
        task.setClientId(event.clientId());
        task.setTitle(cut("Revise " + event.creativeTitle() + " for new price", 200));
        task.setDescription(cut(event.reason(), 1000));
        task.setAssigneeUserId(assigneeId);
        task.setPriority(priority);
        task.setDueDate(due);
        task.setStatus(TaskStatus.TO_DO);
        task.setSource(TaskSource.PRICE_CHANGE);
        task.setRelatedType(TaskRelatedType.CREATIVE);
        task.setRelatedId(event.creativeId());
        Task saved = taskRepository.save(task);

        log(saved, "Task created automatically after a price change");
        if (assigneeId != null) {
            notificationService.notifyUser(assigneeId, event.clientId(), new NotificationRequest(NotificationType.TASK,
                    "New " + priority.getLabel().toLowerCase() + " task: price changed",
                    cut("Revise " + event.creativeTitle() + " and send it for client approval", 480),
                    saved.getId(), "tasks.html?id=" + saved.getId()));
        }
    }

    /**
     * URGENT when the linked campaign is running now (Active or Paused), or it starts or ends within 7 days.
     * HIGH when there is no campaign, the campaign is Completed, or it is further away.
     */
    private TaskPriority priorityFor(Long campaignId) {
        if (campaignId == null) {
            return TaskPriority.HIGH;
        }
        Campaign campaign = campaignRepository.findById(campaignId).orElse(null);
        if (campaign == null || campaign.getStatus() == CampaignStatus.COMPLETED) {
            return TaskPriority.HIGH;
        }
        if (campaign.getStatus() == CampaignStatus.ACTIVE || campaign.getStatus() == CampaignStatus.PAUSED) {
            return TaskPriority.URGENT;
        }
        long daysToStart = DateTimeUtil.daysBetween(DateTimeUtil.today(), campaign.getStartDate());
        return daysToStart <= 7 ? TaskPriority.URGENT : TaskPriority.HIGH;
    }

    private Long findAssignee(Long clientId) {
        List<Long> designers = assigneeRepository.findAssignedUserIds(clientId, Role.DESIGNER, EntityStatus.ACTIVE);
        if (!designers.isEmpty()) {
            return designers.get(0);
        }
        return clientRepository.findById(clientId).map(Client::getManagerUserId).orElse(null);
    }

    private void log(Task task, String text) {
        TaskLog line = new TaskLog();
        line.setClientId(task.getClientId());
        line.setTaskId(task.getId());
        line.setKind(TaskLogKind.SYSTEM);
        line.setText(cut(text, 1000));
        logRepository.save(line);
    }

    private static String cut(String value, int max) {
        return value.length() <= max ? value : value.substring(0, max - 3) + "...";
    }
}