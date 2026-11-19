package com.parceltracking.services;

import com.parceltracking.Exceptions.InvalidShipmentException;
import com.parceltracking.Exceptions.ShipmentNotFoundException;
import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.events.ShipmentStatusUpdatedEvent;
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

    private final ShipmentEventProducer shipmentEventProducer;

    public TrackingEventServiceImpl(
            ShipmentRepository shipmentRepository,
            TrackingEventRepository trackingEventRepository,
            ShipmentStatusService shipmentStatusService,
            ShipmentEventProducer shipmentEventProducer
    ) {
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
        this.shipmentStatusService = shipmentStatusService;
        this.shipmentEventProducer = shipmentEventProducer;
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


        // kafka saving the event
        ShipmentStatusUpdatedEvent statusUpdatedEvent =
                new ShipmentStatusUpdatedEvent(
                        shipment.getId(),
                        shipment.getTrackingNumber(),
                        shipment.getRecipient(),
                        shipment.getRecipientPhone(),
                        savedEvent.getStatus(),
                        savedEvent.getLocation()
                );

        shipmentEventProducer.publishShipmentStatusUpdated(statusUpdatedEvent);

        return Mapper.mapToTrackingEventResponse(savedEvent);
    }
}