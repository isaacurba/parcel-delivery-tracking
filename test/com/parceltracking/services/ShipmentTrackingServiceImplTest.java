package com.parceltracking.services;

import com.parceltracking.Exceptions.ShipmentNotFoundException;
import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.response.ShipmentTrackingResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShipmentTrackingServiceImplTest {

    @Mock
    private ShipmentRepository shipmentRepository;

    @Mock
    private TrackingEventRepository trackingEventRepository;

    @InjectMocks
    private ShipmentTrackingServiceImpl shipmentTrackingService;

    @Test
    void trackShipmentSuccessfullyTest() {

        String trackingNumber = "PCL-123456789ABC";

        Shipment shipment = new Shipment();
        shipment.setId(1L);
        shipment.setTrackingNumber(trackingNumber);
        shipment.setSender("Isaac");
        shipment.setRecipient("John");
        shipment.setDestinationCity("Abuja");
        shipment.setCurrentStatus(ShipmentStatus.IN_TRANSIT);

        TrackingEvent firstEvent = new TrackingEvent();
        firstEvent.setId(1L);
        firstEvent.setShipment(shipment);
        firstEvent.setStatus(ShipmentStatus.PICKED_UP);
        firstEvent.setLocation("Lagos");
        firstEvent.setNote("Parcel collected");

        TrackingEvent secondEvent = new TrackingEvent();
        secondEvent.setId(2L);
        secondEvent.setShipment(shipment);
        secondEvent.setStatus(ShipmentStatus.IN_TRANSIT);
        secondEvent.setLocation("Ibadan");
        secondEvent.setNote("Parcel on its way");

        when(shipmentRepository.findByTrackingNumber(trackingNumber))
                .thenReturn(Optional.of(shipment));

        when(trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(1L))
                .thenReturn(List.of(firstEvent, secondEvent));

        ShipmentTrackingResponse response =
                shipmentTrackingService.trackShipment(trackingNumber);

        assertNotNull(response);
        assertEquals(trackingNumber, response.getTrackingNumber());
        assertEquals("Isaac", response.getSender());
        assertEquals("John", response.getRecipient());
        assertEquals("Abuja", response.getDestinationCity());
        assertEquals(ShipmentStatus.IN_TRANSIT, response.getCurrentStatus());

        assertEquals(2, response.getTrackingEvents().size());
        assertEquals(
                ShipmentStatus.PICKED_UP,
                response.getTrackingEvents().get(0).getStatus()
        );
        assertEquals(
                ShipmentStatus.IN_TRANSIT,
                response.getTrackingEvents().get(1).getStatus()
        );

        verify(shipmentRepository).findByTrackingNumber(trackingNumber);
        verify(trackingEventRepository).findByShipmentIdOrderByEventTimeAsc(1L);
    }

    @Test
    void throwExceptionWhenTrackingNumberDoesNotExistTest() {

        String trackingNumber = "PCL-INVALID123";

        when(shipmentRepository.findByTrackingNumber(trackingNumber))
                .thenReturn(Optional.empty());

        assertThrows(
                ShipmentNotFoundException.class,
                () -> shipmentTrackingService.trackShipment(trackingNumber)
        );

        verify(shipmentRepository).findByTrackingNumber(trackingNumber);

        verify(trackingEventRepository, never())
                .findByShipmentIdOrderByEventTimeAsc(anyLong());
    }

    @Test
    void returnEmptyTrackingHistoryWhenNoEventsExistTest() {

        String trackingNumber = "PCL-123456789ABC";

        Shipment shipment = new Shipment();
        shipment.setId(1L);
        shipment.setTrackingNumber(trackingNumber);
        shipment.setSender("Isaac");
        shipment.setRecipient("John");
        shipment.setDestinationCity("Abuja");
        shipment.setCurrentStatus(ShipmentStatus.CREATED);

        when(shipmentRepository.findByTrackingNumber(trackingNumber))
                .thenReturn(Optional.of(shipment));

        when(trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(1L))
                .thenReturn(List.of());

        ShipmentTrackingResponse response =
                shipmentTrackingService.trackShipment(trackingNumber);

        assertNotNull(response);
        assertEquals(trackingNumber, response.getTrackingNumber());
        assertEquals(ShipmentStatus.CREATED, response.getCurrentStatus());
        assertTrue(response.getTrackingEvents().isEmpty());

        verify(shipmentRepository).findByTrackingNumber(trackingNumber);
        verify(trackingEventRepository).findByShipmentIdOrderByEventTimeAsc(1L);
    }

}