package Util;

import Entity.Account;
import Entity.Customer;
import Entity.Loan;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class HibernateUtil {

    // Single instance — created only once
    private static SessionFactory sessionFactory;

    // Private constructor — nobody can create object of this class
    private HibernateUtil() {}

    // Build SessionFactory from hibernate.cfg.xml
    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Customer.class)
                    .addAnnotatedClass(Account.class)
                    .addAnnotatedClass(Loan.class)
                    .addAnnotatedClass(Transaction.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            System.out.println("SessionFactory creation failed: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // Give SessionFactory — create only if not already created
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            sessionFactory = buildSessionFactory();
        }
        return sessionFactory;
    }

    // Give Session to DAO classes
    public static Session openSession() {
        return getSessionFactory().openSession();
    }

    // Close everything when app shuts down
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }


}
