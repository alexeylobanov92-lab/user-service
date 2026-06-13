package dao;

import config.HibernateUtil;
import entity.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;


public class UserDao implements Dao{

    private static final Logger logger = LogManager.getLogger(UserDao.class);
    private final SessionFactory factory = HibernateUtil.getFactory();

    @Override
    public void save(User user) {
        logger.debug("Сохранение пользователя: {}", user);
        Transaction transaction = null;
        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
            logger.info("Пользователь успешно сохранён с ID: {}", user.getId());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            logger.error("Ошибка при сохранении пользователя: {}", e.getMessage(), e);
            throw new RuntimeException("Ошибка при сохранении пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public User findById(Integer id) {
        logger.debug("Поиск пользователя по ID: {}", id);
        if (id == null) {
            logger.warn("Попытка поиска с null ID");
            return null;
        }
        try (Session session = factory.openSession()) {
            User user = session.get(User.class, id);
            if (user == null) {
                logger.warn("Пользователь с ID {} не найден", id);
            } else {
                logger.debug("Пользователь найден: {}", user);
            }
            return user;
        }
    }


    @Override
    public List<User> findAll() {
        logger.debug("Поиск всех пользователей");
        try (Session session = factory.openSession()) {
            List<User> users = session.createQuery("FROM User", User.class).list();
            logger.info("Найдено {} пользователей", users.size());
            return users;
        }
    }

    @Override
    public void update(User user) {
        logger.debug("Обновление пользователя: {}", user);
        if (user == null || user.getId() == null) {
            logger.warn("Невозможно обновить пользователя: id не указан");
            throw new RuntimeException("Невозможно обновить пользователя: id не указан");
        }

        Transaction transaction = null;
        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(user);
            transaction.commit();
            logger.info("Пользователь с ID {} успешно обновлён", user.getId());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            logger.error("Ошибка при обновлении пользователя: {}", e.getMessage(), e);
            throw new RuntimeException("Ошибка при обновлении пользователя: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        logger.debug("Удаление пользователя по ID: {}", id);
        if (id == null) {
            logger.warn("Невозможно удалить пользователя: id не указан");
            throw new RuntimeException("Невозможно удалить пользователя: id не указан");
        }

        Transaction transaction = null;
        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) {
                session.remove(user);
                logger.info("Пользователь с ID {} успешно удалён", id);
            }else {
                logger.warn("Пользователь с ID {} не найден для удаления", id);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            logger.error("Ошибка при удалении пользователя: {}", e.getMessage(), e);
            throw new RuntimeException("Ошибка при удалении пользователя: " + e.getMessage(), e);
        }
    }
}
