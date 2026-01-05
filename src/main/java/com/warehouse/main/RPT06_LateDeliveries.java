package com.warehouse.main;

import java.time.LocalDate;
import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT06_LateDeliveries {

    public void execute(int warehouseId, LocalDate from, LocalDate to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select d.dispatchId, d.orderId, o.promisedDate,
                   d.deliveredDate, d.courier
            from Dispatch d, SalesOrder o
            where d.orderId = o.orderId
              and d.warehouseId = :wid
              and d.deliveredDate > o.promisedDate
              and d.dispatchDate between :f and :t
        """, Object[].class)
        .setParameter("wid", warehouseId)
        .setParameter("f", from)
        .setParameter("t", to)
        .list()
        .forEach(r ->
            System.out.println("Dispatch " + r[0] +
                    " Late | Courier=" + r[4])
        );

        s.close();
    }
}
