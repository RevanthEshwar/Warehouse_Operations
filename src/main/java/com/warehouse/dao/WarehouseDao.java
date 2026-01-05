package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Warehouse;
import com.warehouse.util.HibernateUtil;

public class WarehouseDao {

    public void save(Warehouse w) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(w);
        tx.commit();
        s.close();
    }

    public Warehouse getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Warehouse w = s.get(Warehouse.class, id);
        s.close();
        return w;
    }
}
