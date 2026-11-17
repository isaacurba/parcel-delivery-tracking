package com.parceltracking.services;

import com.parceltracking.Exceptions.AppException;
import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.dtos.request.AddTrackingEventRequest;
import com.parceltracking.dtos.response.TrackingEventResponse;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrackingEventServiceImplTest {

    @Mock
    private ShipmentRepository shipmentRepository;

    @Mock
    private TrackingEventRepository trackingEventRepository;

    @Mock
    private ShipmentStatusService shipmentStatusService;

    @InjectMocks
    private TrackingEventServiceImpl trackingEventService;

    @Test
    void addTrackingEventSuccessfullyTest() {

        Long shipmentId = 1L;

        Shipment shipment = new Shipment();
        shipment.setId(shipmentId);
        shipment.setTrackingNumber("PCL-123456789ABC");
        shipment.setCurrentStatus(ShipmentStatus.PICKED_UP);

        AddTrackingEventRequest request = new AddTrackingEventRequest();
        request.setStatus(ShipmentStatus.IN_TRANSIT);
        request.setLocation("Lagos");
        request.setNote("Parcel is on its way");

        when(shipmentRepository.findById(shipmentId))
                .thenReturn(Optional.of(shipment));

        when(shipmentStatusService.canTransitionTo(
                ShipmentStatus.PICKED_UP,
                ShipmentStatus.IN_TRANSIT
        )).thenReturn(true);

        when(trackingEventRepository.save(any(TrackingEvent.class)))
                .thenAnswer(invocation -> {
                    TrackingEvent event = invocation.getArgument(0);
                    event.setId(1L);
                    return event;
                });

        TrackingEventResponse response =
                trackingEventService.addTrackingEvent(shipmentId, request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("PCL-123456789ABC", response.getTrackingNumber());
        assertEquals(ShipmentStatus.IN_TRANSIT, response.getStatus());
        assertEquals("Lagos", response.getLocation());

        assertEquals(ShipmentStatus.IN_TRANSIT, shipment.getCurrentStatus());

        verify(shipmentRepository).save(shipment);
        verify(trackingEventRepository).save(any(TrackingEvent.class));
    }

    @Test
    void throwExceptionWhenStatusTransitionIsInvalidTest() {

        Long shipmentId = 1L;

        Shipment shipment = new Shipment();
        shipment.setId(shipmentId);
        shipment.setCurrentStatus(ShipmentStatus.PICKED_UP);

        AddTrackingEventRequest request = new AddTrackingEventRequest();
        request.setStatus(ShipmentStatus.DELIVERED);
        request.setLocation("Lagos");
        request.setNote("Parcel delivered");

        when(shipmentRepository.findById(shipmentId))
                .thenReturn(Optional.of(shipment));

        when(shipmentStatusService.canTransitionTo(
                ShipmentStatus.PICKED_UP,
                ShipmentStatus.DELIVERED
        )).thenReturn(false);

        assertThrows(
                AppException.class,
                () -> trackingEventService.addTrackingEvent(shipmentId, request)
        );

        verify(shipmentRepository, never()).save(any(Shipment.class));
        verify(trackingEventRepository, never()).save(any(TrackingEvent.class));
    }

    @Test
    void throwExceptionWhenShipmentDoesNotExistTest() {

        Long shipmentId = 99L;

        AddTrackingEventRequest request = new AddTrackingEventRequest();
        request.setStatus(ShipmentStatus.IN_TRANSIT);
        request.setLocation("Lagos");
        request.setNote("Parcel is moving");

        when(shipmentRepository.findById(shipmentId))
                .thenReturn(Optional.empty());

        assertThrows(
                AppException.class,
                () -> trackingEventService.addTrackingEvent(shipmentId, request)
        );

        verify(shipmentStatusService, never())
                .canTransitionTo(any(), any());

        verify(shipmentRepository, never()).save(any(Shipment.class));

        verify(trackingEventRepository, never()).save(any(TrackingEvent.class));
    }
}