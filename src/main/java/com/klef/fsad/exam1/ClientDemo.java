package com.klef.fsad.exam1;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Transport.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Transport t = new Transport();
        t.setId(1);
        t.setName("Truck");
        t.setDate("2026-03-12");
        t.setStatus("In Transit");
        t.setSource("Hyderabad");
        t.setDestination("Chennai");

        session.save(t);

        tx.commit();

        System.out.println("Record Inserted");

        Query q = session.createQuery("from Transport");

        List<Transport> list = q.list();

        for(Transport tr : list)
        {
            System.out.println(tr);
        }

        session.close();
        sf.close();
    }
}