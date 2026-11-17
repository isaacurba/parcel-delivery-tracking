package com.parceltracking.data.repositories;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ShipmentRepositoryTest {

    @Autowired
    private ShipmentRepository shipmentRepository;

    private Shipment createShipment(String trackingNumber, ShipmentStatus status) {
        Shipment shipment = new Shipment();

        shipment.setTrackingNumber(trackingNumber);
        shipment.setSender("Isaac");
        shipment.setRecipient("John");
        shipment.setRecipientPhone("08012345678");
        shipment.setDestinationCity("Abuja");
        shipment.setCurrentStatus(status);

        return shipment;
    }

    @Test
    void saveShipmentTest() {
        Shipment shipment = createShipment("PARCEL-001", ShipmentStatus.CREATED);

        Shipment savedShipment = shipmentRepository.saveAndFlush(shipment);

        assertNotNull(savedShipment.getId());
        assertEquals("PARCEL-001", savedShipment.getTrackingNumber());
    }

    @Test
    void findShipmentByTrackingNumberTest() {
        Shipment shipment = createShipment("PARCEL-002", ShipmentStatus.CREATED);

        shipmentRepository.saveAndFlush(shipment);

        var result = shipmentRepository.findByTrackingNumber("PARCEL-002");

        assertTrue(result.isPresent());
        assertEquals("John", result.get().getRecipient());
    }

    @Test
    void returnEmptyWhenTrackingNumberDoesNotExistTest() {
        var result = shipmentRepository.findByTrackingNumber("INVALID-001");

        assertTrue(result.isEmpty());
    }

    @Test
    void findShipmentsByCurrentStatusTest() {
        Shipment shipment = createShipment("PARCEL-003", ShipmentStatus.IN_TRANSIT);

        shipmentRepository.saveAndFlush(shipment);

        var result = shipmentRepository.findByCurrentStatus(ShipmentStatus.IN_TRANSIT);

        assertFalse(result.isEmpty());
        assertEquals(ShipmentStatus.IN_TRANSIT, result.get(0).getCurrentStatus());
    }

    @Test
    void notAllowDuplicateTrackingNumbersTest() {
        Shipment firstShipment = createShipment("PARCEL-004", ShipmentStatus.CREATED);
        Shipment secondShipment = createShipment("PARCEL-004", ShipmentStatus.CREATED);

        shipmentRepository.saveAndFlush(firstShipment);

        assertThrows(DataIntegrityViolationException.class, () ->
                shipmentRepository.saveAndFlush(secondShipment)
        );
    }}