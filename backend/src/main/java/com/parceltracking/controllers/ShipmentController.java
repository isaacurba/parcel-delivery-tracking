package com.parceltracking.controllers;

import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.dtos.request.CreateShipmentRequest;
import com.parceltracking.dtos.response.CreateShipmentResponse;
import com.parceltracking.dtos.response.ShipmentListResponse;
import com.parceltracking.services.ShipmentListService;
import com.parceltracking.services.ShipmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;
    private final ShipmentListService shipmentListService;

    public ShipmentController(ShipmentService shipmentService, ShipmentListService shipmentListService) {
        this.shipmentService = shipmentService;
        this.shipmentListService = shipmentListService;
    }

    @PostMapping
    public ResponseEntity<CreateShipmentResponse> createShipment(@Valid @RequestBody CreateShipmentRequest request) {
        CreateShipmentResponse response = shipmentService.createShipment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ShipmentListResponse>> getShipments(@RequestParam(required = false) ShipmentStatus status) {
        List<ShipmentListResponse> responses = shipmentListService.getShipments(status);

        return ResponseEntity.ok(responses);
    }
}