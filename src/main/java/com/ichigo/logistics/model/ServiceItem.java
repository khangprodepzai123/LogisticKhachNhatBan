package com.ichigo.logistics.model;

import java.util.List;

/**
 * Represents a core logistics service offered by the company.
 */
public class ServiceItem {

    private final String code;
    private final String title;
    private final String subtitle;
    private final String description;
    private final List<String> highlights;

    public ServiceItem(String code, String title, String subtitle, String description, List<String> highlights) {
        this.code = code;
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.highlights = highlights;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getHighlights() {
        return highlights;
    }
}
