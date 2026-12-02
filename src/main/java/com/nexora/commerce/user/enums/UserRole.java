package com.nexora.commerce.user.enums;

public enum UserRole {

    CUSTOMER("CUSTOMER"),
    ADMIN("ADMIN"),
    MERCHANT("MERCHANT");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}