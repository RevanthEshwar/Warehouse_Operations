package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT10_PagedOrderListing {

    public void execute(int warehouseId, int pageNo, int pageSize) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            from SalesOrder o
            where o.warehouseId = :wid
            order by o.orderDate desc
        """)
        .setParameter("wid", warehouseId)
        .setFirstResult((pageNo - 1) * pageSize)
        .setMaxResults(pageSize)
        .list()
        .forEach(System.out::println);

        s.close();
    }
}
