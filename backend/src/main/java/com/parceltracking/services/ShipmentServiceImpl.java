package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.request.CreateShipmentRequest;
import com.parceltracking.dtos.response.CreateShipmentResponse;
import com.parceltracking.util.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final TrackingEventRepository trackingEventRepository;

    public ShipmentServiceImpl(ShipmentRepository shipmentRepository,TrackingEventRepository trackingEventRepository) {
        this.shipmentRepository = shipmentRepository;
        this.trackingEventRepository = trackingEventRepository;
    }

    @Override
    @Transactional
    public CreateShipmentResponse createShipment(CreateShipmentRequest request) {

        Shipment shipment = Mapper.mapToShipment(request);

        String trackingNumber = "PCL-" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toUpperCase();

        shipment.setTrackingNumber(trackingNumber);
        shipment.setCurrentStatus(ShipmentStatus.CREATED);

        Shipment savedShipment = shipmentRepository.save(shipment);

        TrackingEvent initialEvent = new TrackingEvent();
        initialEvent.setShipment(savedShipment);
        initialEvent.setStatus(ShipmentStatus.CREATED);
        initialEvent.setLocation(savedShipment.getDestinationCity());
        initialEvent.setNote("Shipment created");

        trackingEventRepository.save(initialEvent);

        return Mapper.mapToCreateShipmentResponse(savedShipment);
    }
}