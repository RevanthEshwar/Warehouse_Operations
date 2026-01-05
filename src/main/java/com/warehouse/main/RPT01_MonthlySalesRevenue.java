package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT01_MonthlySalesRevenue {

    public void execute(int m, int y) {

        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select o.warehouseId, sum(i.qty * i.sellingPrice)
            from SalesOrder o, OrderItem i
            where o.orderId = i.orderId
              and month(o.orderDate)=:m
              and year(o.orderDate)=:y
              and o.status <> 'CANCELLED'
            group by o.warehouseId
        """, Object[].class)
        .setParameter("m", m)
        .setParameter("y", y)
        .list()
        .forEach(r ->
            System.out.println("Warehouse " + r[0] + " Revenue = " + r[1])
        );

        s.close();
    }
}
