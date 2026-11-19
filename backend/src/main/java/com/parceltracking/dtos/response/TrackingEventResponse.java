package com.parceltracking.dtos.response;

import com.parceltracking.data.models.ShipmentStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class TrackingEventResponse {

    private Long id;
    private String trackingNumber;
    private ShipmentStatus status;
    private String location;
    private String note;
    private OffsetDateTime eventTime;
}