package com.parceltracking.util;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.dtos.request.AddTrackingEventRequest;
import com.parceltracking.dtos.request.CreateShipmentRequest;
import com.parceltracking.dtos.response.CreateShipmentResponse;
import com.parceltracking.dtos.response.TrackingEventResponse;

public class Mapper {

    public static Shipment mapToShipment(CreateShipmentRequest request) {
        Shipment shipment = new Shipment();

        shipment.setSender(request.getSender());
        shipment.setRecipient(request.getRecipient());
        shipment.setRecipientPhone(request.getRecipientPhone());
        shipment.setDestinationCity(request.getDestinationCity());

        return shipment;
    }

    public static CreateShipmentResponse mapToCreateShipmentResponse(Shipment shipment) {
        CreateShipmentResponse response = new CreateShipmentResponse();

        response.setId(shipment.getId());
        response.setTrackingNumber(shipment.getTrackingNumber());
        response.setSender(shipment.getSender());
        response.setRecipient(shipment.getRecipient());
        response.setDestinationCity(shipment.getDestinationCity());
        response.setCurrentStatus(shipment.getCurrentStatus());

        return response;
    }

    public static TrackingEventResponse mapToTrackingEventResponse(TrackingEvent event) {
        TrackingEventResponse response = new TrackingEventResponse();

        response.setId(event.getId());
        response.setTrackingNumber(event.getShipment().getTrackingNumber());
        response.setStatus(event.getStatus());
        response.setLocation(event.getLocation());
        response.setNote(event.getNote());
        response.setEventTime(event.getEventTime());

        return response;
    }

    public static TrackingEvent mapToCreateTrackingEvent(AddTrackingEventRequest request) {

        TrackingEvent event = new TrackingEvent();
        event.setStatus(request.getStatus());
        event.setLocation(request.getLocation());
        event.setNote(request.getNote());

        return event;

    }
}