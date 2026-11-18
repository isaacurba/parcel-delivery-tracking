package com.parceltracking.controllers;

import com.parceltracking.dtos.request.AddTrackingEventRequest;
import com.parceltracking.dtos.response.TrackingEventResponse;
import com.parceltracking.services.TrackingEventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipments")
public class TrackingEventController {

    private final TrackingEventService trackingEventService;

    public TrackingEventController(TrackingEventService trackingEventService) {
        this.trackingEventService = trackingEventService;
    }

    @PostMapping("/{id}/events")
    public ResponseEntity<TrackingEventResponse> addTrackingEvent(@PathVariable Long id, @Valid @RequestBody AddTrackingEventRequest request) {
        TrackingEventResponse response = trackingEventService.addTrackingEvent(id, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}