package com.angeldevs.notificationservice.interfaces.rest.resources;

public record NotificationResource(
        Long id,
        String title,
        String message,
        Long userId,
        String type,
        String status
) {
}
