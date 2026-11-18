package com.parceltracking.services;

import com.parceltracking.dtos.response.ShipmentTrackingResponse;

public interface ShipmentTrackingService {

    ShipmentTrackingResponse trackShipment(String trackingNumber);
}