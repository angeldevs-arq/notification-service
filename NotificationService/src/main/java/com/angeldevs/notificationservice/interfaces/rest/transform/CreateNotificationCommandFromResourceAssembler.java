package com.angeldevs.notificationservice.interfaces.rest.transform;

import com.angeldevs.notificationservice.domain.model.commands.CreateNotificationCommand;
import com.angeldevs.notificationservice.interfaces.rest.resources.CreateNotificationResource;

public class CreateNotificationCommandFromResourceAssembler {
    public static CreateNotificationCommand toCommandFromResource(CreateNotificationResource resource) {
        return new CreateNotificationCommand(
                resource.title(),
                resource.message(),
                resource.userId(),
                resource.type()
        );
    }
}
