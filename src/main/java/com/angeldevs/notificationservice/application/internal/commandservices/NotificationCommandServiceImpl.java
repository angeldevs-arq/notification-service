package com.angeldevs.notificationservice.application.internal.commandservices;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import com.angeldevs.notificationservice.domain.model.commands.CreateNotificationCommand;
import com.angeldevs.notificationservice.domain.model.commands.UpdateNotificationStatusCommand;
import com.angeldevs.notificationservice.domain.model.valueobjects.NotificationStatus;
import com.angeldevs.notificationservice.domain.model.valueobjects.NotificationType;
import com.angeldevs.notificationservice.domain.services.NotificationCommandService;
import com.angeldevs.notificationservice.infrastructure.persistence.jpa.repositories.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationCommandServiceImpl implements NotificationCommandService {

    private final NotificationRepository notificationRepository;

    public NotificationCommandServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public Notification handle(CreateNotificationCommand command) {

        if (!isValidEnumValue(NotificationType.class, command.type()))
            throw new RuntimeException("Invalid notification type: " + command.type());

        var notification = new Notification(command);

        try {
            notificationRepository.save(notification);
        } catch (Exception e) {
            throw new IllegalArgumentException("Error while saving course: " + e.getMessage());
        }
        return notification;
    }

    @Override
    public Notification handle(UpdateNotificationStatusCommand command) {

        if (!isValidEnumValue(NotificationStatus.class, command.status()))
            throw new RuntimeException("Invalid notification status: " + command.status());

        var notification = notificationRepository.findById(command.notificationId())
                .orElseThrow(
                        () -> new IllegalArgumentException("Notification not found with id: " + command.notificationId())
                );

        notification.updateStatus(command);

        return notificationRepository.save(notification);
    }

    private boolean isValidEnumValue(Class<? extends Enum<?>> enumClass, String value) {
        for (Enum<?> enumConstant : enumClass.getEnumConstants()) {
            if (enumConstant.name().equals(value)) {
                return true;
            }
        }
        return false;
    }
}
