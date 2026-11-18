package com.parceltracking.dtos.response;

import com.parceltracking.data.models.ShipmentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class ShipmentListResponse {
    private Long id;
    private String trackingNumber;
    private String sender;
    private String recipient;
    private String recipientPhone;
    private String destinationCity;
    private ShipmentStatus currentStatus;
    private OffsetDateTime createdAt;
}