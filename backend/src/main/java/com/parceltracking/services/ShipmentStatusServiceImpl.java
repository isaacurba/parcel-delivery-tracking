package com.parceltracking.services;

import com.parceltracking.data.models.ShipmentStatus;
import org.springframework.stereotype.Service;

@Service
public class ShipmentStatusServiceImpl implements ShipmentStatusService {

    public boolean canTransitionTo(ShipmentStatus currentStatus, ShipmentStatus nextStatus) {
        return switch (currentStatus) {
            case CREATED -> nextStatus == ShipmentStatus.PICKED_UP;
            case PICKED_UP -> nextStatus == ShipmentStatus.IN_TRANSIT;
            case IN_TRANSIT, FAILED -> nextStatus == ShipmentStatus.OUT_FOR_DELIVERY;
            case OUT_FOR_DELIVERY -> nextStatus == ShipmentStatus.DELIVERED ||
                            nextStatus == ShipmentStatus.FAILED;
            case DELIVERED -> false;
        };
    }
}