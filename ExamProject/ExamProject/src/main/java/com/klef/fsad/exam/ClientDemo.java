package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // Insert
        Transaction tx = session.beginTransaction();

        Payment p = new Payment();
        p.setName("Neha");
        p.setDate(new Date());
        p.setStatus("SUCCESS");
        p.setAmount(2500.00);

        session.save(p);
        tx.commit();
        System.out.println("Record Inserted");

        // Delete using HQL named parameter
        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery("delete from Payment where id = :pid");
        q.setParameter("pid", 1);
        int result = q.executeUpdate();

        tx2.commit();
        System.out.println(result + " Record Deleted");

        session.close();
        sf.close();
    }
}
