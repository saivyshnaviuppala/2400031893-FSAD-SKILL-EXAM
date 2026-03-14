package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Library lib = new Library(
                "Java Programming",
                "Java Book",
                new Date(),
                "Available"
        );

        session.save(lib);
        System.out.println("Library record inserted");

        tx.commit();

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Library l = session2.get(Library.class, 1);

        if(l != null) {
            session2.delete(l);
            System.out.println("Record Deleted");
        }

        tx2.commit();
        session.close();
        session2.close();
    }
}
