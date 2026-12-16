package com.ichigo.logistics.model;

/**
 * Represents a regional logistics hub or corporate office.
 */
public class OfficeLocation {

    private final String name;
    private final String role;
    private final String postalCode;
    private final String address;
    private final String phone;
    private final String hours;

    public OfficeLocation(String name, String role, String postalCode, String address, String phone, String hours) {
        this.name = name;
        this.role = role;
        this.postalCode = postalCode;
        this.address = address;
        this.phone = phone;
        this.hours = hours;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getHours() {
        return hours;
    }
}
