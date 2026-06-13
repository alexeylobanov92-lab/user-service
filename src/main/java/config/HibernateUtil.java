package config;

import entity.User;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

   private static final SessionFactory factory;

   static {
       try {
           factory = new Configuration()
                   .configure("hibernate.cfg.xml")
                   .addAnnotatedClass(User.class)
                   .buildSessionFactory();
       }catch (Throwable exp) {
           System.err.println("Ошибка создания SessionFactory " + exp);
           throw new ExceptionInInitializerError(exp);
       }
   }

   public static SessionFactory getFactory(){
       return factory;
   }

   public static void shutdown(){
       if(factory != null) {
           factory.close();
       }
   }

}
