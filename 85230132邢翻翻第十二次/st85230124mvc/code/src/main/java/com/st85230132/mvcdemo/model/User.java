package com.st85230132.mvcdemo.model;

/**
 * 用户实体类 —— 对应 user_table 表（username 为主键）
 */
public class User {

    private String username;
    private String password;
    private String userState;
    private String email;
    private Integer age;

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserState() {
        return userState;
    }

    public void setUserState(String userState) {
        this.userState = userState;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", userState='" + userState + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
