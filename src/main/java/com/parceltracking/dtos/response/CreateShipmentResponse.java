package com.parceltracking.dtos.response;

import com.parceltracking.data.models.ShipmentStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateShipmentResponse {

    private Long id;
    private String trackingNumber;
    private String sender;
    private String recipient;
    private String destinationCity;
    private ShipmentStatus currentStatus;
}