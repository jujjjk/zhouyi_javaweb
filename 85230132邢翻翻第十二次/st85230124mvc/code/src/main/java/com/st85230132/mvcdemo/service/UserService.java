package com.st85230132.mvcdemo.service;

import com.st85230132.mvcdemo.dao.UserDao;
import com.st85230132.mvcdemo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户业务层
 */
@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    /**
     * 登录验证
     */
    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public List<User> findAll() {
        return userDao.findAll();
    }

    public User findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    public int save(User user) {
        return userDao.save(user);
    }

    public int update(String originalUsername, User user) {
        return userDao.update(originalUsername, user);
    }

    public int delete(String username) {
        return userDao.delete(username);
    }
}
