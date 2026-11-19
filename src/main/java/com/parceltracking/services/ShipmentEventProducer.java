package com.parceltracking.services;

import com.parceltracking.dtos.events.ShipmentStatusUpdatedEvent;

public interface ShipmentEventProducer {
    void publishShipmentStatusUpdated(ShipmentStatusUpdatedEvent event);
}