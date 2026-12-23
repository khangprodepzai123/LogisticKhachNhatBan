package com.ichigo.logistics.model;

/**
 * Represents a single transit checkpoint event for a shipment.
 */
public class TrackingEvent {

    private final String timestamp;
    private final String location;
    private final String status;
    private final String note;

    public TrackingEvent(String timestamp, String location, String status, String note) {
        this.timestamp = timestamp;
        this.location = location;
        this.status = status;
        this.note = note;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }
}
