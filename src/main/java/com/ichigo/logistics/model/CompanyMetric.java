package com.ichigo.logistics.model;

/**
 * Represents a key company performance or scale metric.
 */
public class CompanyMetric {

    private final String value;
    private final String unit;
    private final String label;

    public CompanyMetric(String value, String unit, String label) {
        this.value = value;
        this.unit = unit;
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    public String getLabel() {
        return label;
    }
}
