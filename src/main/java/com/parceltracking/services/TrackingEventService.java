package com.parceltracking.services;

import com.parceltracking.dtos.request.AddTrackingEventRequest;
import com.parceltracking.dtos.response.TrackingEventResponse;

public interface TrackingEventService {

    TrackingEventResponse addTrackingEvent(Long shipmentId, AddTrackingEventRequest request);

}