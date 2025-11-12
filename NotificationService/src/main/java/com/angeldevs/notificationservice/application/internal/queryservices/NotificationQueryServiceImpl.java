package com.angeldevs.notificationservice.application.internal.queryservices;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import com.angeldevs.notificationservice.domain.model.queries.GetAllNotificationByUserIdQuery;
import com.angeldevs.notificationservice.domain.services.NotificationQueryService;
import com.angeldevs.notificationservice.infrastructure.persistence.jpa.repositories.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationQueryServiceImpl implements NotificationQueryService {

    private final NotificationRepository notificationRepository;

    public NotificationQueryServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public List<Notification> handle(GetAllNotificationByUserIdQuery query) {
        return notificationRepository.findAllByUserId(query.userId());
    }
}
