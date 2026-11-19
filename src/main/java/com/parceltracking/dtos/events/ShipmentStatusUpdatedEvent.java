package com.parceltracking.dtos.events;

import com.parceltracking.data.models.ShipmentStatus;

public record ShipmentStatusUpdatedEvent(
        Long shipmentId,
        String trackingNumber,
        String recipient,
        String recipientPhone,
        ShipmentStatus status,
        String location
) {
}