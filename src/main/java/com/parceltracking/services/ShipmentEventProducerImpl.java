package com.parceltracking.services;

import com.parceltracking.dtos.events.ShipmentStatusUpdatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShipmentEventProducerImpl implements ShipmentEventProducer {

    private static final String TOPIC = "shipment.status_updated";

    private final KafkaTemplate<String, ShipmentStatusUpdatedEvent> kafkaTemplate;

    public ShipmentEventProducerImpl(KafkaTemplate<String, ShipmentStatusUpdatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishShipmentStatusUpdated(ShipmentStatusUpdatedEvent event) {
        kafkaTemplate.send(TOPIC, event.trackingNumber(), event);
    }
}