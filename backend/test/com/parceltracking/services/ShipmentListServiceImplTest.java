package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.repositories.ShipmentRepository;
import com.parceltracking.dtos.response.ShipmentListResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShipmentListServiceImplTest {

    @Mock
    private ShipmentRepository shipmentRepository;

    @InjectMocks
    private ShipmentListServiceImpl shipmentListService;

    @Test
    void returnAllShipmentsWhenStatusIsNullTest() {
        Shipment shipment = new Shipment();
        shipment.setId(1L);
        shipment.setTrackingNumber("PCL-123456789ABC");
        shipment.setSender("Isaac");
        shipment.setRecipient("John");
        shipment.setRecipientPhone("08012345678");
        shipment.setDestinationCity("Lagos");
        shipment.setCurrentStatus(ShipmentStatus.CREATED);

        when(shipmentRepository.findAll()).thenReturn(List.of(shipment));

        List<ShipmentListResponse> responses =
                shipmentListService.getShipments(null);

        assertEquals(1, responses.size());
        assertEquals("PCL-123456789ABC", responses.get(0).getTrackingNumber());
        assertEquals("Isaac", responses.get(0).getSender());
        assertEquals("John", responses.get(0).getRecipient());

        verify(shipmentRepository).findAll();
        verify(shipmentRepository, never()).findByCurrentStatus(any());
    }

    @Test
    void returnShipmentsFilteredByStatusTest() {
        Shipment shipment = new Shipment();
        shipment.setId(2L);
        shipment.setTrackingNumber("PCL-987654321ABC");
        shipment.setCurrentStatus(ShipmentStatus.IN_TRANSIT);

        when(shipmentRepository.findByCurrentStatus(ShipmentStatus.IN_TRANSIT))
                .thenReturn(List.of(shipment));

        List<ShipmentListResponse> responses =
                shipmentListService.getShipments(ShipmentStatus.IN_TRANSIT);

        assertEquals(1, responses.size());
        assertEquals(ShipmentStatus.IN_TRANSIT, responses.get(0).getCurrentStatus());

        verify(shipmentRepository).findByCurrentStatus(ShipmentStatus.IN_TRANSIT);
        verify(shipmentRepository, never()).findAll();
    }

    @Test
    void returnEmptyListWhenNoShipmentsExistTest() {
        when(shipmentRepository.findAll()).thenReturn(List.of());

        List<ShipmentListResponse> responses =
                shipmentListService.getShipments(null);

        assertNotNull(responses);
        assertTrue(responses.isEmpty());

        verify(shipmentRepository).findAll();
    }
}