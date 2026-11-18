package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.dtos.response.ShipmentListResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShipmentListServiceImpl implements ShipmentListService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentListServiceImpl(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShipmentListResponse> getShipments(ShipmentStatus status) {

        List<Shipment> shipments;

        if (status == null) shipments = shipmentRepository.findAll();
        else shipments = shipmentRepository.findByCurrentStatus(status);

        List<ShipmentListResponse> responses = new ArrayList<>();

        for (Shipment shipment : shipments) {
            ShipmentListResponse response = createResponse(shipment);

            responses.add(response);
        }

        return responses;
    }

    private static ShipmentListResponse createResponse(Shipment shipment) {
        ShipmentListResponse response = new ShipmentListResponse();

        response.setId(shipment.getId());
        response.setTrackingNumber(shipment.getTrackingNumber());
        response.setSender(shipment.getSender());
        response.setRecipient(shipment.getRecipient());
        response.setRecipientPhone(shipment.getRecipientPhone());
        response.setDestinationCity(shipment.getDestinationCity());
        response.setCurrentStatus(shipment.getCurrentStatus());
        response.setCreatedAt(shipment.getCreatedAt());
        return response;
    }
}