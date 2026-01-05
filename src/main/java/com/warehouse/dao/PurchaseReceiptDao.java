package com.warehouse.dao;

import org.hibernate.*;
import com.warehouse.entity.PurchaseReceipt;
import com.warehouse.util.HibernateUtil;

public class PurchaseReceiptDao {
    public void save(PurchaseReceipt pr) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(pr);
        tx.commit();
        s.close();
    }
}
