package com.angeldevs.notificationservice.interfaces.rest.resources;

public record CreateNotificationResource(
        String title,
        String message,
        Long userId,
        String type
) {
}
