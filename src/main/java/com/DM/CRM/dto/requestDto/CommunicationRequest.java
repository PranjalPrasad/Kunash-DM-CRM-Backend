package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.CommunicationDirection;
import com.DM.CRM.enums.CommunicationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Log one interaction. date defaults to today.
 * via is used only by Feedback, Requirement change, Approval, Commitment.
 * change is used only by Requirement change. dueDate is used only by Commitment.
 */
public record CommunicationRequest(
        @NotNull CommunicationType type,
        @Size(max = 30) String via,
        CommunicationDirection direction,
        LocalDate date,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 4000) String detail,
        @Size(max = 4000) String change,
        LocalDate dueDate) {
}
