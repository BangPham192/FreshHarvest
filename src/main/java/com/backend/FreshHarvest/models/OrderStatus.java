package com.backend.FreshHarvest.models;

public enum OrderStatus {
    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    public static final OrderStatus[] ORDER_STATUSES = new OrderStatus[] {
        PENDING,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED
    };
}
