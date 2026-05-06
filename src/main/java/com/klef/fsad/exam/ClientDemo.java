package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Service s1 = new Service("Cleaning", new Date(), "Pending", 500.0);
        Service s2 = new Service("Repair", new Date(), "Completed", 1200.0);
        Service s3 = new Service("Painting", new Date(), "Pending", 2000.0);

        session.save(s1);
        session.save(s2);
        session.save(s3);

        tx.commit();
        session.close();

        System.out.println("Records Inserted Successfully");

        session = factory.openSession();
        tx = session.beginTransaction();

        String updateHQL = "UPDATE Service SET name = :name, status = :status WHERE id = :id";

        Query updateQuery = session.createQuery(updateHQL);
        updateQuery.setParameter("name", "Maintenance");
        updateQuery.setParameter("status", "In Progress");
        updateQuery.setParameter("id", 1);

        int rowsUpdated = updateQuery.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Rows Updated: " + rowsUpdated);

        session = factory.openSession();

        Query<Service> selectQuery = session.createQuery("FROM Service", Service.class);

        List<Service> services = selectQuery.list();

        System.out.println("----- Service Records -----");

        for (Service s : services) {
            System.out.println(s.getId() + " | " + s.getName() + " | " +
                    s.getDate() + " | " + s.getStatus() + " | " + s.getCost());
        }

        session.close();
        factory.close();
    }
}