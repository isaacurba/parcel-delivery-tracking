package com.parceltracking.dtos.response;

import com.parceltracking.data.models.ShipmentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
public class ShipmentTrackingResponse {

    private String trackingNumber;
    private String sender;
    private String recipient;
    private String destinationCity;
    private ShipmentStatus currentStatus;
    private OffsetDateTime createdAt;
    private List<TrackingEventResponse> trackingEvents;
}