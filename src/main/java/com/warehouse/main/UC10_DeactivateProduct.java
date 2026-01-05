package com.warehouse.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.warehouse.util.HibernateUtil;

public class UC10_DeactivateProduct {

    public void execute() {
        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Product ID: ");
        int id = sc.nextInt();

        int rows = session.createQuery(
            "update Product set status='INACTIVE' where productId=:id")
            .setParameter("id", id)
            .executeUpdate();

        tx.commit();
        session.close();

        System.out.println(rows > 0 ? "Product deactivated" : "Product not found");
    }
}
