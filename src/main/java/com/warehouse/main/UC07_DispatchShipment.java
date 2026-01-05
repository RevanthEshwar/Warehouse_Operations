package com.warehouse.main;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.*;
import com.warehouse.util.HibernateUtil;

public class UC07_DispatchShipment {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Dispatch d = new Dispatch();

            System.out.print("Dispatch ID: ");
            d.setDispatchId(sc.nextInt());

            System.out.print("Warehouse ID: ");
            d.setWarehouseId(sc.nextInt());

            System.out.print("Order ID: ");
            int orderId = sc.nextInt();
            d.setOrderId(orderId);

            d.setDispatchDate(LocalDate.now());
            sc.nextLine();

            System.out.print("Courier: ");
            d.setCourier(sc.nextLine());

            System.out.print("Tracking No: ");
            d.setTrackingNo(sc.nextLine());

            d.setStatus("IN_TRANSIT");
            session.save(d);

            session.createQuery(
                "update SalesOrder set status='DISPATCHED' where orderId=:id")
                .setParameter("id", orderId)
                .executeUpdate();

            List<OrderItem> items = session.createQuery(
                "from OrderItem where orderId=:id", OrderItem.class)
                .setParameter("id", orderId)
                .list();

            for (OrderItem oi : items) {
                StockLedger sl = new StockLedger();
                sl.setLedgerId((int)(System.nanoTime()%100000));
                sl.setWarehouseId(d.getWarehouseId());
                sl.setProductId(oi.getProductId());
                sl.setMovementDate(LocalDate.now());
                sl.setMovementType("OUT");
                sl.setQty(oi.getQty());
                sl.setRefType("ORDER");
                sl.setRefId(orderId);

                session.save(sl);
            }

            tx.commit();
            System.out.println("Shipment dispatched");

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
