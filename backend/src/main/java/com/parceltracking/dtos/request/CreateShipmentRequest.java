package com.parceltracking.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateShipmentRequest {

    @NotBlank(message = "Sender is required")
    @Size(max = 150, message = "Sender name cannot exceed 150 characters")
    private String sender;

    @NotBlank(message = "Recipient is required")
    @Size(max = 150, message = "Recipient name cannot exceed 150 characters")
    private String recipient;

    @NotBlank(message = "Recipient phone is required")
    @Pattern(
            regexp = "^[0-9+\\- ]{7,20}$",
            message = "Please provide a valid phone number"
    )
    private String recipientPhone;

    @NotBlank(message = "Destination city is required")
    @Size(max = 100, message = "Destination city cannot exceed 100 characters")
    private String destinationCity;
}