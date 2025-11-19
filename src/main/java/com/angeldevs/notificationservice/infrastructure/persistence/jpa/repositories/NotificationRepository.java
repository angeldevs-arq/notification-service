package com.angeldevs.notificationservice.infrastructure.persistence.jpa.repositories;

import com.angeldevs.notificationservice.domain.model.aggregates.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByUserId(Long userId);
}
