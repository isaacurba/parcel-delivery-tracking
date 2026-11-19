package com.parceltracking.services;

import com.parceltracking.data.models.ShipmentStatus;

public interface ShipmentStatusService {
    boolean canTransitionTo(ShipmentStatus currentStatus, ShipmentStatus nextStatus);
}