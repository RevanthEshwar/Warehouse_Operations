package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT09_ReadableRevenueReport {

    public void execute(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select c.name, sum(i.qty * i.sellingPrice)
            from Customer c, SalesOrder o, OrderItem i
            where c.customerId = o.customerId
              and o.orderId = i.orderId
              and month(o.orderDate)=:m
              and year(o.orderDate)=:y
              and o.status <> 'CANCELLED'
            group by c.name
            order by sum(i.qty * i.sellingPrice) desc
        """, Object[].class)
        .setParameter("m", month)
        .setParameter("y", year)
        .list()
        .forEach(r ->
            System.out.println(r[0] + " Revenue=" + r[1])
        );

        s.close();
    }
}
