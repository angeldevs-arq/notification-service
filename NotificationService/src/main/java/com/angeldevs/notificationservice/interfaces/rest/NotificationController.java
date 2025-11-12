package com.angeldevs.notificationservice.interfaces.rest;

import com.angeldevs.notificationservice.domain.model.commands.UpdateNotificationStatusCommand;
import com.angeldevs.notificationservice.domain.model.queries.GetAllNotificationByUserIdQuery;
import com.angeldevs.notificationservice.domain.services.NotificationCommandService;
import com.angeldevs.notificationservice.domain.services.NotificationQueryService;
import com.angeldevs.notificationservice.interfaces.rest.resources.CreateNotificationResource;
import com.angeldevs.notificationservice.interfaces.rest.resources.NotificationResource;
import com.angeldevs.notificationservice.interfaces.rest.transform.CreateNotificationCommandFromResourceAssembler;
import com.angeldevs.notificationservice.interfaces.rest.transform.NotificationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/notification", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Notification", description = "Notification Management Endpoints")
public class NotificationController {

    private final NotificationCommandService notificationCommandService;
    private final NotificationQueryService notificationQueryService;

    public NotificationController(NotificationCommandService notificationCommandService, NotificationQueryService notificationQueryService) {
        this.notificationCommandService = notificationCommandService;
        this.notificationQueryService = notificationQueryService;
    }

    @PostMapping
    public ResponseEntity<NotificationResource> createNotification(@RequestBody CreateNotificationResource resource) {

        var notificationCommand = CreateNotificationCommandFromResourceAssembler
                .toCommandFromResource(resource);
        var notification = notificationCommandService.handle(notificationCommand);
        if (notification == null)
            return ResponseEntity.badRequest().build();

        var notificationResource = NotificationResourceFromEntityAssembler.toResourceFromEntity(notification);
        return new ResponseEntity<>(notificationResource, HttpStatus.CREATED);
    }

    @PutMapping("/{notificationId}/status/{notificationStatus}")
    public ResponseEntity<NotificationResource> updateNotificationStatus(@PathVariable Long notificationId, @PathVariable String notificationStatus) {

        var updatedCommand = new UpdateNotificationStatusCommand(notificationId, notificationStatus);

        var notification = notificationCommandService.handle(updatedCommand);
        if (notification == null)
            return ResponseEntity.badRequest().build();

        var notificationResource = NotificationResourceFromEntityAssembler.toResourceFromEntity(notification);
        return new ResponseEntity<>(notificationResource, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationResource>> getByUserId(@PathVariable Long userId) {

        var notifications = notificationQueryService.handle(new GetAllNotificationByUserIdQuery(userId));

        var notificationsResources = notifications.stream()
                .map(NotificationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(notificationsResources);
    }

}
