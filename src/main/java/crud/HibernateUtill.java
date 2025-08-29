package crud;

import org.hibernate.HibernateException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;



public class HibernateUtill {
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration().configure().buildSessionFactory();
        } catch (HibernateException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSESSION_FACTORY() {
        return SESSION_FACTORY;
    }
    
    public void shutSessionDown(){
        SESSION_FACTORY.close();
    }
}


//package crud;
//
//import org.hibernate.SessionFactory;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.HibernateException;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//
//public class HibernateUtill {
//    private static final SessionFactory sessionFactory;
//    private static final Logger logger = Logger.getLogger(HibernateUtill.class.getName());
//
//    static {
//        try {
//            // Create the SessionFactory from hibernate.cfg.xml
//            sessionFactory = new Configuration().configure().buildSessionFactory();
//            logger.log(Level.INFO, "Hibernate SessionFactory created successfully");
//        } catch (HibernateException ex) {
//            logger.log(Level.SEVERE, "Initial SessionFactory creation failed", ex);
//            throw new ExceptionInInitializerError(ex);
//        } catch (Exception ex) {
//            logger.log(Level.SEVERE, "Unexpected error during SessionFactory creation", ex);
//            throw new ExceptionInInitializerError(ex);
//        }
//    }
//
//    public static SessionFactory getSessionFactory() {
//        if (sessionFactory == null) {
//            throw new IllegalStateException("SessionFactory is not initialized");
//        }
//        return sessionFactory;
//    }
//    
//    public static void shutdown() {
//        if (sessionFactory != null && !sessionFactory.isClosed()) {
//            sessionFactory.close();
//            logger.log(Level.INFO, "Hibernate SessionFactory closed");
//        }
//    }
//}