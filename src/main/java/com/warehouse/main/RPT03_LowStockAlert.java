package com.warehouse.main;

import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT03_LowStockAlert {

    public void execute(int warehouseId) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select p.productId,
                   sum(case when l.movementType='IN' then l.qty else -l.qty end),
                   p.reorderLevel
            from Product p, StockLedger l
            where p.productId = l.productId
              and l.warehouseId = :wid
            group by p.productId, p.reorderLevel
            having sum(case when l.movementType='IN' then l.qty else -l.qty end)
                   < p.reorderLevel
        """, Object[].class)
        .setParameter("wid", warehouseId)
        .list()
        .forEach(r ->
            System.out.println("Product " + r[0] +
                    " Stock=" + r[1] +
                    " ReorderLevel=" + r[2])
        );

        s.close();
    }
}
