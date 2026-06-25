package com.st85230132.mvcdemo.dao;

import com.st85230132.mvcdemo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户 DAO —— 使用 JdbcTemplate，操作 user_table 表（主键：username）
 */
@Repository
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 登录校验：根据用户名和密码查询用户
     */
    public User login(String username, String password) {
        String sql = "SELECT username, password, user_state AS userState, email, age " +
                     "FROM user_table WHERE username = ? AND password = ?";
        List<User> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class),
                username, password);
        return list.isEmpty() ? null : list.get(0);
    }

    /**
     * 查询所有用户
     */
    public List<User> findAll() {
        String sql = "SELECT username, user_state AS userState, email, age " +
                     "FROM user_table ORDER BY username";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    /**
     * 根据用户名查询
     */
    public User findByUsername(String username) {
        String sql = "SELECT username, password, user_state AS userState, email, age " +
                     "FROM user_table WHERE username = ?";
        List<User> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), username);
        return list.isEmpty() ? null : list.get(0);
    }

    /**
     * 新增用户
     */
    public int save(User user) {
        String sql = "INSERT INTO user_table (username, password, user_state, email, age) " +
                     "VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, user.getUsername(), user.getPassword(),
                user.getUserState(), user.getEmail(), user.getAge());
    }

    /**
     * 更新用户（通过原始用户名定位记录）
     */
    public int update(String originalUsername, User user) {
        String sql = "UPDATE user_table SET username = ?, password = ?, user_state = ?, " +
                     "email = ?, age = ? WHERE username = ?";
        return jdbcTemplate.update(sql, user.getUsername(), user.getPassword(),
                user.getUserState(), user.getEmail(), user.getAge(), originalUsername);
    }

    /**
     * 删除用户
     */
    public int delete(String username) {
        String sql = "DELETE FROM user_table WHERE username = ?";
        return jdbcTemplate.update(sql, username);
    }
}
