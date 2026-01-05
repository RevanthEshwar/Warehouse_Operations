package com.warehouse.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "dispatch")
public class Dispatch {

    @Id
    @Column(name = "dispatch_id")
    private int dispatchId;

    @Column(name = "warehouse_id")
    private int warehouseId;

    @Column(name = "order_id")
    private int orderId;

    @Column(name = "dispatch_date")
    private LocalDate dispatchDate;

    private String courier;

    @Column(name = "tracking_no")
    private String trackingNo;

    @Column(name = "delivered_date")
    private LocalDate deliveredDate;

    private String status;

    public int getDispatchId() { return dispatchId; }
    public void setDispatchId(int dispatchId) { this.dispatchId = dispatchId; }

    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public LocalDate getDispatchDate() { return dispatchDate; }
    public void setDispatchDate(LocalDate dispatchDate) { this.dispatchDate = dispatchDate; }

    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }

    public String getTrackingNo() { return trackingNo; }
    public void setTrackingNo(String trackingNo) { this.trackingNo = trackingNo; }

    public LocalDate getDeliveredDate() { return deliveredDate; }
    public void setDeliveredDate(LocalDate deliveredDate) { this.deliveredDate = deliveredDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
