package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.SalesOrder;
import com.warehouse.util.HibernateUtil;

public class SalesOrderDao {

    public void save(SalesOrder o) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(o);
        tx.commit();
        s.close();
    }
}
