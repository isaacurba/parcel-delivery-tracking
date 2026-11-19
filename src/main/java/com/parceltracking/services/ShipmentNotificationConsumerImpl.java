package com.parceltracking.services;

import com.parceltracking.data.models.Shipment;
import com.parceltracking.data.models.SmsOutbox;
import com.parceltracking.data.repositories.SmsOutboxRepository;
import com.parceltracking.dtos.events.ShipmentStatusUpdatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ShipmentNotificationConsumerImpl implements ShipmentNotificationConsumer {

    private final SmsOutboxRepository smsOutboxRepository;

    public ShipmentNotificationConsumerImpl(SmsOutboxRepository smsOutboxRepository) {
        this.smsOutboxRepository = smsOutboxRepository;
    }

    @KafkaListener(
            topics = "shipment.status_updated",
            groupId = "parcel-tracking-group"
    )
    public void consumeShipmentStatusUpdated(ShipmentStatusUpdatedEvent event) {

        SmsOutbox smsOutbox = new SmsOutbox();

        Shipment shipment = new Shipment();
        shipment.setId(event.shipmentId());

        smsOutbox.setShipment(shipment);
        smsOutbox.setTrackingNumber(event.trackingNumber());
        smsOutbox.setRecipientPhone(event.recipientPhone());

        smsOutbox.setMessage(
                "Hello " + event.recipient()
                        + ", your shipment " + event.trackingNumber()
                        + " is now " + event.status()
                        + " at " + event.location() + "."
        );

        smsOutboxRepository.save(smsOutbox);
    }
}