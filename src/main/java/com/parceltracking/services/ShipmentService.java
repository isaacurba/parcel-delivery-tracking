package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.dtos.request.CreateShipmentRequest;
import com.parceltracking.dtos.response.CreateShipmentResponse;

public interface ShipmentService {

    CreateShipmentResponse createShipment(CreateShipmentRequest request);

}