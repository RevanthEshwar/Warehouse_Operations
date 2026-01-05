package com.warehouse.main;

import java.time.LocalDate;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.warehouse.entity.*;
import com.warehouse.util.HibernateUtil;

public class UC09_ProcessReturn {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        ReturnLog r = new ReturnLog();

        System.out.print("Return ID: ");
        r.setReturnId(sc.nextInt());

        System.out.print("Warehouse ID: ");
        r.setWarehouseId(sc.nextInt());

        System.out.print("Order ID: ");
        r.setOrderId(sc.nextInt());

        System.out.print("Product ID: ");
        r.setProductId(sc.nextInt());

        System.out.print("Qty: ");
        int qty = sc.nextInt();
        r.setQty(qty);
        sc.nextLine();

        System.out.print("Reason: ");
        r.setReason(sc.nextLine());

        System.out.print("Refund Amount: ");
        r.setRefundAmount(sc.nextDouble());

        r.setReturnDate(LocalDate.now());
        r.setStatus("OPEN");

        session.save(r);

        StockLedger sl = new StockLedger();
        sl.setLedgerId((int)(System.nanoTime()%100000));
        sl.setWarehouseId(r.getWarehouseId());
        sl.setProductId(r.getProductId());
        sl.setMovementDate(LocalDate.now());
        sl.setMovementType("IN");
        sl.setQty(qty);
        sl.setRefType("RETURN");
        sl.setRefId(r.getReturnId());

        session.save(sl);

        tx.commit();
        session.close();

        System.out.println("Return processed");
    }
}
