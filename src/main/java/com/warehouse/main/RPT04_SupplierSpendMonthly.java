package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT04_SupplierSpendMonthly {

    public void execute(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select r.supplierId, sum(pi.qty * pi.unitCost)
            from PurchaseReceipt r, PurchaseItem pi
            where r.receiptId = pi.receiptId
              and month(r.receiptDate)=:m
              and year(r.receiptDate)=:y
            group by r.supplierId
            order by sum(pi.qty * pi.unitCost) desc
        """, Object[].class)
        .setParameter("m", month)
        .setParameter("y", year)
        .list()
        .forEach(r ->
            System.out.println("Supplier " + r[0] + " Spend = " + r[1])
        );

        s.close();
    }
}
