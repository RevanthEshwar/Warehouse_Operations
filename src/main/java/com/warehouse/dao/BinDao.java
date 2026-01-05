package com.warehouse.dao;

import org.hibernate.*;
import com.warehouse.entity.Bin;
import com.warehouse.util.HibernateUtil;

public class BinDao {
    public void save(Bin b) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(b);
        tx.commit();
        s.close();
    }
}
