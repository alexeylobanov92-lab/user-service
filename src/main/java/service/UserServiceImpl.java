package service;

import dao.Dao;
import dao.UserDao;
import entity.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class UserServiceImpl implements UserService {

    private static final Logger logger = LogManager.getLogger(UserServiceImpl.class);
    private final Dao userDao = new UserDao();

    @Override
    public void createUser(String name, String email, Integer age) {
        logger.info("Создание нового пользователя: name={}, email={}, age={}", name, email, age);
        validateUserData(name, email, age);
        User user = new User(name, email, age);
        userDao.save(user);
        logger.info("Пользователь успешно создан: {}", user);
        System.out.println("Пользователь создан");

    }

    @Override
    public User getUserById(Integer id) {
        logger.debug("Поиск пользователя по ID: {}", id);
         if (id == null || id <= 0 ){
             logger.warn("Некорректный ID: {}", id);
             System.out.println("Некорректный ID");
             return null;
         }
         User user = userDao.findById(id);
         if(user == null){
             logger.warn("Пользователь с ID {} не найден", id);
             System.out.println("Пользователь не найден с ID = " + id);
         }
         return user;
    }

    @Override
    public List<User> getAllUsers() {
        logger.debug("Запрос списка всех пользователей");
            List<User> users = userDao.findAll();
            logger.info("Найдено {} пользователей", users.size());
            if (users.isEmpty()) {
                System.out.println("Список пользователей пуст");
            }
            return users;
    }


    @Override
    public void updateUser(Integer id, String name, String email, Integer age) {
        logger.info("Обновление пользователя с ID: {}", id);
        User user = userDao.findById(id);
        if(user == null){
            System.out.println("Пользователь не найден с ID " + id);
            return;
        }
        if (name != null && !name.trim().isEmpty()) {
            user.setName(name.trim());
        }
        if (email != null && !email.trim().isEmpty()) {
            user.setEmail(email.trim().toLowerCase());
        }
        if (age != null && age > 18 && age < 120){
            user.setAge(age);
        }
        userDao.update(user);
        logger.info("Пользователь с ID {} обновлён", id);
        System.out.println("Пользователь обновлен");
    }


    @Override
    public void deleteUser(Integer id) {
        logger.info("Удаление пользователя с ID: {}", id);
        if(id == null || id <= 0){
            System.out.println("Введен некорректный ID");
            return;
        }
        User user = userDao.findById(id);
        if (user == null){
            System.out.println("Пользователь не найден с ID " + id);
            logger.warn("Пользователь с ID {} не найден для удаления", id);
            return;
        }
        userDao.delete(id);
        logger.info("Пользователь с ID {} удалён", id);
        System.out.println("Пользователь удален");

    }

    private void validateUserData(String name, String email, Integer age){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Имя не может быть пустым");
        }

        if (containsDigit(name)) {
            throw new IllegalArgumentException("Имя не должно содержать цифры");
        }

        if (email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Почта не может быть пустой");
        }

        if (age == null || age < 18 || age > 120){
            throw new IllegalArgumentException("Возраст должен быть от 18 до 120");
        }
    }

    private boolean containsDigit(String str) {
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }
}
