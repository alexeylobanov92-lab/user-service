package config;

import entity.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {


    private static final Logger logger = LogManager.getLogger(HibernateUtil.class);
   private static final SessionFactory factory;

   static {
       try {
           logger.info("Инициализация SessionFactory...");
           factory = new Configuration()
                   .configure("hibernate.cfg.xml")
                   .addAnnotatedClass(User.class)
                   .buildSessionFactory();
           logger.info("SessionFactory успешно создана!");
       }catch (Throwable exp) {
           logger.error("Ошибка создания SessionFactory: {}",exp.getMessage(), exp);
           throw new ExceptionInInitializerError(exp);
       }
   }

   public static SessionFactory getFactory(){
       return factory;
   }

   public static void shutdown(){
       if(factory != null) {
           logger.info("Закрытие SessionFactory...");
           factory.close();
           logger.info("SessionFactory закрыта.");
       }
   }

}
