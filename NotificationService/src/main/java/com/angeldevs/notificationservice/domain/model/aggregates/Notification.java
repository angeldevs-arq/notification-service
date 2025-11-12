package com.angeldevs.notificationservice.domain.model.aggregates;

import com.angeldevs.notificationservice.domain.model.commands.CreateNotificationCommand;
import com.angeldevs.notificationservice.domain.model.commands.UpdateNotificationStatusCommand;
import com.angeldevs.notificationservice.domain.model.valueobjects.NotificationStatus;
import com.angeldevs.notificationservice.domain.model.valueobjects.NotificationType;
import com.angeldevs.notificationservice.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;

@Getter
@Entity
public class Notification extends AuditableAbstractAggregateRoot<Notification> {

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "status", nullable = false)
    private NotificationStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private NotificationType type;

    public Notification() {
    }

    public Notification(CreateNotificationCommand command) {
        this.title = command.title();
        this.message = command.message();
        this.userId = command.userId();
        this.status = NotificationStatus.SENT;
        this.type = NotificationType.valueOf(command.type());
    }

    public Notification updateStatus(UpdateNotificationStatusCommand command) {
        this.status = NotificationStatus.valueOf(command.status());
        return this;
    }
}
