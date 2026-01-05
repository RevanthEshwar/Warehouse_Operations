package com.warehouse.main;

import java.time.LocalDate;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.warehouse.util.HibernateUtil;

public class UC08_ConfirmDelivery {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Dispatch ID: ");
        int id = sc.nextInt();

        int rows = session.createQuery(
            "update Dispatch set status='DELIVERED', deliveredDate=:d where dispatchId=:id")
            .setParameter("d", LocalDate.now())
            .setParameter("id", id)
            .executeUpdate();

        tx.commit();
        session.close();

        System.out.println(rows > 0 ? "Delivery confirmed" : "Dispatch not found");
    }
}
