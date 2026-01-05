package com.warehouse.main;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.PurchaseItem;
import com.warehouse.entity.PurchaseReceipt;
import com.warehouse.entity.StockLedger;
import com.warehouse.util.HibernateUtil;

public class UC05_CreatePurchaseReceipt {

    public void execute() {

        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            PurchaseReceipt pr = new PurchaseReceipt();

            System.out.print("Receipt ID: ");
            pr.setReceiptId(sc.nextInt());

            System.out.print("Warehouse ID: ");
            pr.setWarehouseId(sc.nextInt());

            System.out.print("Supplier ID: ");
            pr.setSupplierId(sc.nextInt());
            sc.nextLine();

            pr.setReceiptDate(LocalDate.now());

            System.out.print("Invoice No: ");
            pr.setInvoiceNo(sc.nextLine());

            session.save(pr);

            System.out.print("Number of items: ");
            int n = sc.nextInt();

            double total = 0;

            for (int i = 1; i <= n; i++) {

                PurchaseItem pi = new PurchaseItem();

                System.out.println("---- Item " + i + " ----");

                System.out.print("PurchaseItem ID: ");
                pi.setPurchaseItemId(sc.nextInt());

                pi.setReceiptId(pr.getReceiptId());

                System.out.print("Product ID: ");
                int pid = sc.nextInt();
                pi.setProductId(pid);

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                if (qty <= 0) {
                    throw new RuntimeException("Quantity must be positive");
                }

                pi.setQty(qty);

                System.out.print("Unit Cost: ");
                double cost = sc.nextDouble();
                pi.setUnitCost(cost);

                total += qty * cost;
                session.save(pi);

                StockLedger sl = new StockLedger();
                sl.setLedgerId((int) (System.nanoTime() % 1000000));
                sl.setWarehouseId(pr.getWarehouseId());
                sl.setProductId(pid);
                sl.setMovementDate(LocalDate.now());
                sl.setMovementType("IN");
                sl.setQty(qty);
                sl.setRefType("RECEIPT");
                sl.setRefId(pr.getReceiptId());

                session.save(sl);
            }

            pr.setTotalAmount(total);
            session.update(pr);

            tx.commit();
            System.out.println("Purchase receipt created successfully");

        } catch (Exception e) {
            tx.rollback();
            System.out.println("Error occurred. Transaction rolled back.");
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
