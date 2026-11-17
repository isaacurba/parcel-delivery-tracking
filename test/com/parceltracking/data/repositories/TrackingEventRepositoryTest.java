package com.parceltracking.data.repositories;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.ShipmentStatus;
import com.parceltracking.data.models.TrackingEvent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TrackingEventRepositoryTest {

    @Autowired
    private TrackingEventRepository trackingEventRepository;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Test
    void saveTrackingEventTest() {
        Shipment shipment = createShipment();
        TrackingEvent event = createEvent(shipment, ShipmentStatus.PICKED_UP, "Lagos");

        TrackingEvent savedEvent = trackingEventRepository.saveAndFlush(event);

        assertNotNull(savedEvent.getId());
        assertEquals(ShipmentStatus.PICKED_UP, savedEvent.getStatus());
    }

    @Test
    void findEventsByShipmentIdTest() {
        Shipment shipment = createShipment();

        trackingEventRepository.saveAndFlush(
                createEvent(shipment, ShipmentStatus.PICKED_UP, "Lagos")
        );

        List<TrackingEvent> events =
                trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(shipment.getId());

        assertEquals(1, events.size());
        assertEquals("Lagos", events.get(0).getLocation());
    }

    @Test
    void returnEventsInChronologicalOrderTest() {
        Shipment shipment = createShipment();

        TrackingEvent firstEvent =
                createEvent(shipment, ShipmentStatus.PICKED_UP, "Lagos");

        TrackingEvent secondEvent =
                createEvent(shipment, ShipmentStatus.IN_TRANSIT, "Ibadan");

        trackingEventRepository.saveAndFlush(firstEvent);

        // Small delay so the database timestamps are different.
        try {
            Thread.sleep(1100);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            fail("Test was interrupted");
        }

        trackingEventRepository.saveAndFlush(secondEvent);

        List<TrackingEvent> events =
                trackingEventRepository.findByShipmentIdOrderByEventTimeAsc(shipment.getId());

        assertEquals(2, events.size());
        assertEquals("Lagos", events.get(0).getLocation());
        assertEquals("Ibadan", events.get(1).getLocation());
    }

    private Shipment createShipment() {
        Shipment shipment = new Shipment();
        shipment.setTrackingNumber("PARCEL-" + System.nanoTime());
        shipment.setSender("Isaac");
        shipment.setRecipient("John");
        shipment.setRecipientPhone("08012345678");
        shipment.setDestinationCity("Abuja");
        shipment.setCurrentStatus(ShipmentStatus.CREATED);

        return shipmentRepository.saveAndFlush(shipment);
    }

    private TrackingEvent createEvent(Shipment shipment, ShipmentStatus status, String location) {
        TrackingEvent event = new TrackingEvent();
        event.setShipment(shipment);
        event.setStatus(status);
        event.setLocation(location);
        event.setNote("Shipment update");

        return event;
    }
}