
package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Delivery.class);

        try (SessionFactory factory = cfg.buildSessionFactory();
             Session session = factory.openSession()) {

            // I. Insert Record
            Transaction tx1 = session.beginTransaction();
            Delivery d = new Delivery("Sahil", new Date(), "Delivered", "Hyderabad");
            session.save(d);
            tx1.commit();
            System.out.println("Record Inserted");

            // II. Delete using HQL with named parameter
            Transaction tx2 = session.beginTransaction();
            Query<?> query = session.createQuery("delete from Delivery where id = :id");
            query.setParameter("id", d.getId());

            int result = query.executeUpdate();
            System.out.println("Deleted Rows: " + result);
            tx2.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
