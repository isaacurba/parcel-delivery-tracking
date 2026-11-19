package com.parceltracking.controllers;

import com.parceltracking.dtos.response.ShipmentTrackingResponse;
import com.parceltracking.services.ShipmentTrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/track")
public class ShipmentTrackingController {

    private final ShipmentTrackingService shipmentTrackingService;

    public ShipmentTrackingController(ShipmentTrackingService shipmentTrackingService) {
        this.shipmentTrackingService = shipmentTrackingService;
    }

    @GetMapping("/{trackingNumber}")
    public ResponseEntity<ShipmentTrackingResponse> trackShipment(@PathVariable String trackingNumber) {
        ShipmentTrackingResponse response = shipmentTrackingService.trackShipment(trackingNumber);

        return ResponseEntity.ok(response);
    }
}