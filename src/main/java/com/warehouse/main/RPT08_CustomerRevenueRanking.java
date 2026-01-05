package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT08_CustomerRevenueRanking {

    public void execute(int month, int year) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select o.customerId, sum(i.qty * i.sellingPrice)
            from SalesOrder o, OrderItem i
            where o.orderId = i.orderId
              and month(o.orderDate)=:m
              and year(o.orderDate)=:y
              and o.status <> 'CANCELLED'
            group by o.customerId
            order by sum(i.qty * i.sellingPrice) desc
        """, Object[].class)
        .setParameter("m", month)
        .setParameter("y", year)
        .list()
        .forEach(r ->
            System.out.println("Customer " + r[0] + " Revenue=" + r[1])
        );

        s.close();
    }
}
