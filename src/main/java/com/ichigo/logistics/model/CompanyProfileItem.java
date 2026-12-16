package com.ichigo.logistics.model;

/**
 * Represents a key-value entry in the corporate overview table.
 */
public class CompanyProfileItem {

    private final String label;
    private final String value;

    public CompanyProfileItem(String label, String value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public String getValue() {
        return value;
    }
}
