package com.angeldevs.notificationservice.domain.model.commands;

public record CreateNotificationCommand(
        String title,
        String message,
        Long userId,
        String type
) {
}
