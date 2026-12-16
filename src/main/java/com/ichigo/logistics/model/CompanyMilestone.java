package com.ichigo.logistics.model;

/**
 * Represents a historical milestone in the company's timeline.
 */
public class CompanyMilestone {

    private final String year;
    private final String month;
    private final String title;
    private final String description;

    public CompanyMilestone(String year, String month, String title, String description) {
        this.year = year;
        this.month = month;
        this.title = title;
        this.description = description;
    }

    public String getYear() {
        return year;
    }

    public String getMonth() {
        return month;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}
