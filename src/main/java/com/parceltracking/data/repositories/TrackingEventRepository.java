package com.parceltracking.data.repositories;

import com.parceltracking.data.models.TrackingEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackingEventRepository extends JpaRepository<TrackingEvent, Long> {

    List<TrackingEvent> findByShipmentIdOrderByEventTimeAsc(Long shipmentId);
}