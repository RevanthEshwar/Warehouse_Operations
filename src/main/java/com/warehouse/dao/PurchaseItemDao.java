package com.warehouse.dao;

import org.hibernate.*;
import com.warehouse.entity.PurchaseItem;
import com.warehouse.util.HibernateUtil;

public class PurchaseItemDao {
    public void save(PurchaseItem pi) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(pi);
        tx.commit();
        s.close();
    }
}
