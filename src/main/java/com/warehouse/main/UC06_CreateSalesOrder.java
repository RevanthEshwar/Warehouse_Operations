package com.warehouse.main;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.OrderItem;
import com.warehouse.entity.SalesOrder;
import com.warehouse.entity.StockLedger;
import com.warehouse.util.HibernateUtil;

public class UC06_CreateSalesOrder {

    public void execute() {

        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            SalesOrder order = new SalesOrder();

            System.out.print("Order ID: ");
            order.setOrderId(sc.nextInt());

            System.out.print("Warehouse ID: ");
            order.setWarehouseId(sc.nextInt());

            System.out.print("Customer ID: ");
            order.setCustomerId(sc.nextInt());

            order.setOrderDate(LocalDate.now());

            System.out.print("Promised Date (YYYY-MM-DD): ");
            LocalDate promisedDate = LocalDate.parse(sc.next());
            order.setPromisedDate(promisedDate);

            System.out.print("Status (NEW/PACKED/DISPATCHED): ");
            order.setStatus(sc.next());

            session.save(order);

            System.out.print("No of items: ");
            int n = sc.nextInt();

            for (int i = 1; i <= n; i++) {

                OrderItem oi = new OrderItem();
                StockLedger sl = new StockLedger();

                System.out.println("---- Item " + i + " ----");

                System.out.print("OrderItem ID: ");
                oi.setOrderItemId(sc.nextInt());

                oi.setOrderId(order.getOrderId());

                System.out.print("Product ID: ");
                int pid = sc.nextInt();
                oi.setProductId(pid);

                System.out.print("Qty: ");
                int qty = sc.nextInt();
                oi.setQty(qty);

                System.out.print("Selling Price: ");
                double price = sc.nextDouble();
                oi.setSellingPrice(price);

                session.save(oi);

                // Stock OUT entry
                sl.setLedgerId((int) (System.nanoTime() % 1000000));
                sl.setWarehouseId(order.getWarehouseId());
                sl.setProductId(pid);
                sl.setMovementDate(LocalDate.now());
                sl.setMovementType("OUT");
                sl.setQty(qty);
                sl.setRefType("ORDER");
                sl.setRefId(order.getOrderId());

                session.save(sl);
            }

            tx.commit();
            System.out.println("Sales order created successfully");

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
