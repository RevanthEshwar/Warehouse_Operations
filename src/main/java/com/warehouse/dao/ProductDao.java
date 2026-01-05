package com.warehouse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.warehouse.entity.Product;
import com.warehouse.util.HibernateUtil;

public class ProductDao {

    public void save(Product p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(p);
        tx.commit();
        s.close();
    }

    public void deactivate(int productId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Product p = s.get(Product.class, productId);
        if (p != null) {
            p.setStatus("INACTIVE");
        }
        tx.commit();
        s.close();
    }
}
