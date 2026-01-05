package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Dispatch;
import com.warehouse.util.HibernateUtil;

public class DispatchDao {

    public void save(Dispatch d) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(d);
        tx.commit();
        s.close();
    }

    public Dispatch getById(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Dispatch d = s.get(Dispatch.class, id);
        s.close();
        return d;
    }

    public void update(Dispatch d) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.update(d);
        tx.commit();
        s.close();
    }
}
