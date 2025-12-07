package com.example.inventory.model;

import java.time.LocalDate;

public class Shipment {
    private Integer shipmentId;
    private Integer orderId;
    private Integer warehouseId;
    private LocalDate shipmentDate;
    private String status; // Scheduled, Dispatched, Delivered

    public Integer getShipmentId() { return shipmentId; }
    public void setShipmentId(Integer shipmentId) { this.shipmentId = shipmentId; }
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    public Integer getWarehouseId() { return warehouseId; }
    public void setWarehouseId(Integer warehouseId) { this.warehouseId = warehouseId; }
    public LocalDate getShipmentDate() { return shipmentDate; }
    public void setShipmentDate(LocalDate shipmentDate) { this.shipmentDate = shipmentDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}



