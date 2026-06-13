package dao;

import entity.User;
import java.util.List;


public interface Dao {

    void save(User user);
    User findById(Integer id);
    List<User> findAll();
    void update(User user);
    void delete(Integer id);
}