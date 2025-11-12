package com.angeldevs.notificationservice.domain.model.commands;

public record UpdateNotificationStatusCommand(Long notificationId, String status) {
}
