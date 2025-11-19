package com.angeldevs.notificationservice.domain.services;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import com.angeldevs.notificationservice.domain.model.queries.GetAllNotificationByUserIdQuery;

import java.util.List;

public interface NotificationQueryService {
    List<Notification> handle(GetAllNotificationByUserIdQuery query);
}
