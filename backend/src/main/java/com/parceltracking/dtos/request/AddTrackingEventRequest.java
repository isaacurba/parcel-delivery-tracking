package com.parceltracking.dtos.request;

import com.parceltracking.data.models.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTrackingEventRequest {

    @NotNull(message = "Shipment status is required")
    private ShipmentStatus status;

    @NotBlank(message = "Location is required")
    @Size(max = 150, message = "Location cannot exceed 150 characters")
    private String location;

    @Size(max = 500, message = "Note cannot exceed 500 characters")
    private String note;
}