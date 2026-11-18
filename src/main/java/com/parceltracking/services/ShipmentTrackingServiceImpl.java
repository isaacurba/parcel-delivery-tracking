package com.parceltracking.services;

import com.parceltracking.Exceptions.ShipmentNotFoundException;
import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.response.ShipmentTrackingResponse;
import com.parceltracking.dtos.response.TrackingEventResponse;
import com.parceltracking.util.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShipmentTrackingServiceImpl implements ShipmentTrackingService {

    private final ShipmentRepository shipmentRepository;
    private final TrackingEventRepository trackingEventRepository;

    public ShipmentTrackingServiceImpl(ShipmentRepository shipmentRepository, TrackingEventRepository trackingEventRepository) {
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentTrackingResponse trackShipment(String trackingNumber) {

        Shipment shipment = shipmentRepository.findByTrackingNumber(trackingNumber).orElseThrow(() -> new ShipmentNotFoundException("Shipment not found"));

        List<TrackingEvent> events =
                trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(shipment.getId());

        List<TrackingEventResponse> eventResponses = new ArrayList<>();

        for (TrackingEvent event : events) {
            eventResponses.add(Mapper.mapToTrackingEventResponse(event));
        }

        ShipmentTrackingResponse response = new ShipmentTrackingResponse();

        response.setTrackingNumber(shipment.getTrackingNumber());
        response.setSender(shipment.getSender());
        response.setRecipient(shipment.getRecipient());
        response.setDestinationCity(shipment.getDestinationCity());
        response.setCurrentStatus(shipment.getCurrentStatus());
        response.setCreatedAt(shipment.getCreatedAt());
        response.setTrackingEvents(eventResponses);

        return response;
    }
}