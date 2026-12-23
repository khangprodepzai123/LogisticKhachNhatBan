package com.ichigo.logistics.model;

import java.util.List;

/**
 * Represents a tracked shipment and its chronological checkpoint history.
 */
public class Shipment {

    private final String trackingNumber;
    private final String currentStatus;
    private final String origin;
    private final String destination;
    private final String estimatedDelivery;
    private final List<TrackingEvent> events;

    public Shipment(
            String trackingNumber,
            String currentStatus,
            String origin,
            String destination,
            String estimatedDelivery,
            List<TrackingEvent> events) {
        this.trackingNumber = trackingNumber;
        this.currentStatus = currentStatus;
        this.origin = origin;
        this.destination = destination;
        this.estimatedDelivery = estimatedDelivery;
        this.events = events;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public List<TrackingEvent> getEvents() {
        return events;
    }
}
