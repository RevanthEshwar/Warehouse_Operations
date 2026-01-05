package com.warehouse.main;

import java.time.LocalDate;
import org.hibernate.Session;
import com.warehouse.util.HibernateUtil;

public class RPT05_InboundVsOutbound {

    public void execute(int warehouseId, LocalDate from, LocalDate to) {
        Session s = HibernateUtil.getSessionFactory().openSession();

        s.createQuery("""
            select l.movementDate,
                   sum(case when l.movementType='IN' then l.qty else 0 end),
                   sum(case when l.movementType='OUT' then l.qty else 0 end)
            from StockLedger l
            where l.warehouseId = :wid
              and l.movementDate between :f and :t
            group by l.movementDate
            order by l.movementDate
        """, Object[].class)
        .setParameter("wid", warehouseId)
        .setParameter("f", from)
        .setParameter("t", to)
        .list()
        .forEach(r ->
            System.out.println(r[0] + " IN=" + r[1] + " OUT=" + r[2])
        );

        s.close();
    }
}
