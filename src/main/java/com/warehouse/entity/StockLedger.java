package com.warehouse.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "stock_ledger")
public class StockLedger {

    @Id
    @Column(name = "ledger_id")
    private int ledgerId;

    @Column(name = "warehouse_id")
    private int warehouseId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "movement_date")
    private LocalDate movementDate;

    @Column(name = "movement_type")
    private String movementType;

    private int qty;

    @Column(name = "ref_type")
    private String refType;

    @Column(name = "ref_id")
    private int refId;

    // ✅ GETTERS & SETTERS (REQUIRED)

    public int getLedgerId() {
        return ledgerId;
    }
    public void setLedgerId(int ledgerId) {
        this.ledgerId = ledgerId;
    }

    public int getWarehouseId() {
        return warehouseId;
    }
    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public LocalDate getMovementDate() {
        return movementDate;
    }
    public void setMovementDate(LocalDate movementDate) {
        this.movementDate = movementDate;
    }

    public String getMovementType() {
        return movementType;
    }
    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        this.qty = qty;
    }

    // 🔥 THESE TWO METHODS MUST EXIST
    public String getRefType() {
        return refType;
    }
    public void setRefType(String refType) {
        this.refType = refType;
    }

    public int getRefId() {
        return refId;
    }
    public void setRefId(int refId) {
        this.refId = refId;
    }
}
