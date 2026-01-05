package com.warehouse.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "purchase_receipt")
public class PurchaseReceipt {

    @Id
    @Column(name = "receipt_id")
    private int receiptId;

    @Column(name = "warehouse_id")
    private int warehouseId;

    @Column(name = "supplier_id")
    private int supplierId;

    @Column(name = "receipt_date")
    private LocalDate receiptDate;

    @Column(name = "invoice_no")
    private String invoiceNo;

    @Column(name = "total_amount")
    private double totalAmount;

    public int getReceiptId() { return receiptId; }
    public void setReceiptId(int receiptId) { this.receiptId = receiptId; }

    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public LocalDate getReceiptDate() { return receiptDate; }
    public void setReceiptDate(LocalDate receiptDate) { this.receiptDate = receiptDate; }

    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
