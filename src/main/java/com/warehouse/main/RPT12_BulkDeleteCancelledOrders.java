package com.warehouse.main;

import java.time.LocalDate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.warehouse.util.HibernateUtil;

public class RPT12_BulkDeleteCancelledOrders {

    public void execute(LocalDate cutoff) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        int rows = s.createQuery("""
            delete from SalesOrder o
            where o.status = 'CANCELLED'
              and o.orderDate < :d
        """)
        .setParameter("d", cutoff)
        .executeUpdate();

        tx.commit();
        s.close();

        System.out.println("Orders deleted = " + rows);
    }
}
