package com.parceltracking.services;

import com.parceltracking.Exceptions.InvalidShipmentException;
import com.parceltracking.Exceptions.ShipmentNotFoundException;
import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.request.AddTrackingEventRequest;
import com.parceltracking.dtos.response.TrackingEventResponse;
import com.parceltracking.util.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TrackingEventServiceImpl implements TrackingEventService {

    private final ShipmentRepository shipmentRepository;
    private final TrackingEventRepository trackingEventRepository;
    private final ShipmentStatusService shipmentStatusService;

    public TrackingEventServiceImpl(ShipmentRepository shipmentRepository, TrackingEventRepository trackingEventRepository, ShipmentStatusService shipmentStatusService) {
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
        this.shipmentStatusService = shipmentStatusService;
    }

    @Override
    @Transactional
    public TrackingEventResponse addTrackingEvent(Long shipmentId, AddTrackingEventRequest request) {

        Shipment shipment = shipmentRepository.findById(shipmentId).orElseThrow(() -> new ShipmentNotFoundException("Shipment not found"));

        boolean isValidTransition = shipmentStatusService.canTransitionTo(shipment.getCurrentStatus(),request.getStatus());

        if (!isValidTransition) throw new InvalidShipmentException("Invalid shipment status transition");

        shipment.setCurrentStatus(request.getStatus());
        shipmentRepository.save(shipment);

        TrackingEvent event = Mapper.mapToCreateTrackingEvent(request);
        event.setShipment(shipment);

        TrackingEvent savedEvent = trackingEventRepository.save(event);

        return Mapper.mapToTrackingEventResponse(savedEvent);
    }
}