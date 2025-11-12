package com.angeldevs.notificationservice.domain.services;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import com.angeldevs.notificationservice.domain.model.commands.CreateNotificationCommand;
import com.angeldevs.notificationservice.domain.model.commands.UpdateNotificationStatusCommand;

public interface NotificationCommandService {
    Notification handle(CreateNotificationCommand command);
    Notification handle(UpdateNotificationStatusCommand command);
}
