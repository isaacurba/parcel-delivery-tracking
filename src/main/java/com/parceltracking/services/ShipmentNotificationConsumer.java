package com.parceltracking.services;

import com.parceltracking.dtos.events.ShipmentStatusUpdatedEvent;

public interface ShipmentNotificationConsumer {

    void consumeShipmentStatusUpdated(ShipmentStatusUpdatedEvent event);

}
