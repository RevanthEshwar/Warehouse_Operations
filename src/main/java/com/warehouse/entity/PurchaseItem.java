package com.warehouse.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "purchase_item")
public class PurchaseItem {

    @Id
    @Column(name = "purchase_item_id")
    private int purchaseItemId;

    @Column(name = "receipt_id")
    private int receiptId;

    @Column(name = "product_id")
    private int productId;

    private int qty;

    @Column(name = "unit_cost")
    private double unitCost;

    public int getPurchaseItemId() { return purchaseItemId; }
    public void setPurchaseItemId(int purchaseItemId) { this.purchaseItemId = purchaseItemId; }

    public int getReceiptId() { return receiptId; }
    public void setReceiptId(int receiptId) { this.receiptId = receiptId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public double getUnitCost() { return unitCost; }
    public void setUnitCost(double unitCost) { this.unitCost = unitCost; }
}
