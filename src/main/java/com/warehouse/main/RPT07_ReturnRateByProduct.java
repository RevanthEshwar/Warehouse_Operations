package com.warehouse.main;

import java.time.LocalDate;
import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT07_ReturnRateByProduct {

    public void execute(int warehouseId, LocalDate from, LocalDate to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select r.productId, sum(r.qty)
            from ReturnLog r
            where r.warehouseId = :wid
              and r.returnDate between :f and :t
            group by r.productId
            order by sum(r.qty) desc
        """, Object[].class)
        .setParameter("wid", warehouseId)
        .setParameter("f", from)
        .setParameter("t", to)
        .list()
        .forEach(r ->
            System.out.println("Product " + r[0] + " ReturnedQty=" + r[1])
        );

        s.close();
    }
}
