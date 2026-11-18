package com.parceltracking.services;

import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.dtos.response.ShipmentListResponse;

import java.util.List;

public interface ShipmentListService {

    List<ShipmentListResponse> getShipments(ShipmentStatus status);
}