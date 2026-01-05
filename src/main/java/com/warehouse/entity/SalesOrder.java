package com.warehouse.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "sales_order")
public class SalesOrder {

    @Id
    @Column(name = "order_id")
    private int orderId;

    @Column(name = "warehouse_id")
    private int warehouseId;

    @Column(name = "customer_id")
    private int customerId;

    @Column(name = "order_date")
    private LocalDate orderDate;

    @Column(name = "promised_date")
    private LocalDate promisedDate;

    private String status;

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public LocalDate getPromisedDate() { return promisedDate; }
    public void setPromisedDate(LocalDate promisedDate) { this.promisedDate = promisedDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
