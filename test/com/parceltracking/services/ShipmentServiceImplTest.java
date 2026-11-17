package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.models.TrackingEvent;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.data.repositories.TrackingEventRepository;
import com.parceltracking.dtos.request.CreateShipmentRequest;
import com.parceltracking.dtos.response.CreateShipmentResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShipmentServiceImplTest {

    @Mock
    private ShipmentRepository shipmentRepository;

    @Mock
    private TrackingEventRepository trackingEventRepository;

    @InjectMocks
    private ShipmentServiceImpl shipmentService;

    @Test
    void createShipmentSuccessfullyTest() {

        CreateShipmentRequest request = new CreateShipmentRequest();
        request.setSender("Isaac");
        request.setRecipient("John");
        request.setRecipientPhone("08012345678");
        request.setDestinationCity("Abuja");

        when(shipmentRepository.save(any(Shipment.class)))
                .thenAnswer(invocation -> {
                    Shipment shipment = invocation.getArgument(0);
                    shipment.setId(1L);
                    return shipment;
                });

        CreateShipmentResponse response = shipmentService.createShipment(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertNotNull(response.getTrackingNumber());
        assertTrue(response.getTrackingNumber().startsWith("PCL-"));
        assertEquals("Isaac", response.getSender());
        assertEquals("John", response.getRecipient());
        assertEquals("Abuja", response.getDestinationCity());
        assertEquals(ShipmentStatus.CREATED, response.getCurrentStatus());

        verify(shipmentRepository, times(1)).save(any(Shipment.class));
        verify(trackingEventRepository, times(1)).save(any(TrackingEvent.class));
    }

    @Test
    void createInitialTrackingEventTest() {

        CreateShipmentRequest request = new CreateShipmentRequest();
        request.setSender("Isaac");
        request.setRecipient("John");
        request.setRecipientPhone("08012345678");
        request.setDestinationCity("Abuja");

        when(shipmentRepository.save(any(Shipment.class)))
                .thenAnswer(invocation -> {
                    Shipment shipment = invocation.getArgument(0);
                    shipment.setId(1L);
                    return shipment;
                });

        shipmentService.createShipment(request);

        verify(trackingEventRepository).save(argThat(event ->
                event.getStatus() == ShipmentStatus.CREATED &&
                        event.getLocation().equals("Abuja") &&
                        event.getNote().equals("Shipment created")
        ));
    }
}