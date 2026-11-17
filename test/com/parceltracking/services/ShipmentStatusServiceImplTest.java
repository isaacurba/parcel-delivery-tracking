package com.parceltracking.services;

import com.parceltracking.data.models.ShipmentStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShipmentStatusServiceImplTest {

    private final ShipmentStatusServiceImpl statusService = new ShipmentStatusServiceImpl();

    @Test
    void shouldAllowValidForwardTransition() {
        assertTrue(statusService.canTransitionTo(
                ShipmentStatus.CREATED,
                ShipmentStatus.PICKED_UP
        ));
    }

    @Test
    void shouldRejectBackwardTransition() {
        assertFalse(statusService.canTransitionTo(
                ShipmentStatus.IN_TRANSIT,
                ShipmentStatus.PICKED_UP
        ));
    }

    @Test
    void shouldAllowFailedAfterOutForDelivery() {
        assertTrue(statusService.canTransitionTo(
                ShipmentStatus.OUT_FOR_DELIVERY,
                ShipmentStatus.FAILED
        ));
    }

    @Test
    void shouldAllowRetryAfterFailed() {
        assertTrue(statusService.canTransitionTo(
                ShipmentStatus.FAILED,
                ShipmentStatus.OUT_FOR_DELIVERY
        ));
    }

    @Test
    void shouldRejectUpdatesAfterDelivered() {
        assertFalse(statusService.canTransitionTo(
                ShipmentStatus.DELIVERED,
                ShipmentStatus.FAILED
        ));
    }
}