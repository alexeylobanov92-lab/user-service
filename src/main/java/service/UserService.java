package service;

import entity.User;

import java.util.List;

public interface UserService {

    void createUser(String name, String email, Integer age);

    User getUserById(Integer id);

    List<User> getAllUsers();

    void updateUser(Integer id, String name, String email, Integer age);

    void deleteUser(Integer id);
}
