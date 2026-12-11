package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

/** Body of PUT /settings/notification-prefs. Send only the events that changed, each event once. */
public record NotificationPrefsRequest(@NotEmpty @Size(max = 30) List<@Valid NotificationPrefRequest> items) {
}
