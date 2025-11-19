package com.angeldevs.notificationservice.interfaces.rest.transform;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import com.angeldevs.notificationservice.interfaces.rest.resources.NotificationResource;

public class NotificationResourceFromEntityAssembler {
    public static NotificationResource toResourceFromEntity(Notification entity) {
        return new NotificationResource(entity.getId(), entity.getTitle(), entity.getMessage(), entity.getUserId(), entity.getType().name(), entity.getStatus().name());
    }
}
