package service;

import dao.Dao;
import dao.UserDao;
import entity.User;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final Dao userDao = new UserDao();

    @Override
    public void createUser(String name, String email, Integer age) {
        validateUserData(name, email, age);
        User user = new User(name, email, age);
        userDao.save(user);
        System.out.println("Пользователь создан");

    }

    @Override
    public User getUserById(Integer id) {
         if (id == null || id <= 0 ){
             System.out.println("Некорректный ID");
             return null;
         }
         User user = userDao.findById(id);
         if(user == null){
             System.out.println("Пользователь не найден с ID = " + id);
         }
         return user;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userDao.findAll();
        if(users.isEmpty()){
            System.out.println("Список пользователей пуст");
        }
        return users;
    }

    @Override
    public void updateUser(Integer id, String name, String email, Integer age) {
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
        System.out.println("Пользователь обновлен");
    }


    @Override
    public void deleteUser(Integer id) {
        if(id == null || id <= 0){
            System.out.println("Введен некорректный ID");
            return;
        }
        User user = userDao.findById(id);
        if (user == null){
            System.out.println("Пользователь не найден с ID " + id);
            return;
        }
        userDao.delete(id);
        System.out.println("Пользователь удален");

    }

    private void validateUserData(String name, String email, Integer age){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Имя не может быть пустым");
        }

        if (email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Почта не может быть пустой");
        }

        if (age == null || age < 18 || age > 120){
            throw new IllegalArgumentException("Возраст должен быть от 18 до 120");
        }
    }
}
