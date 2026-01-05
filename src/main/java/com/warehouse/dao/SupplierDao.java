package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Supplier;
import com.warehouse.util.HibernateUtil;

public class SupplierDao {

    public void save(Supplier s1) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(s1);
        tx.commit();
        s.close();
    }
}
