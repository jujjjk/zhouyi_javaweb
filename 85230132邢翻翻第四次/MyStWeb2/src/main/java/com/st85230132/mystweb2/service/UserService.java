package com.st85230132.mystweb2.service;

import com.st85230132.mystweb2.domain.UserInfo;
import com.st85230132.mystweb2.service.dao.UserDao;

public class UserService {


    private UserDao dao;

    public UserService(UserDao userDao) {
        this.dao = userDao;
    }



    public boolean login(String username, String password) {
       //根据用户名，从数据库获取·密码·

        //UserDaoForMysql dao = new UserDaoForMysql();
       /* UserDaoForOracle dao = new UserDaoForOracle();
        String passwordFromDb = dao.getUserPassword(username);*/
        UserInfo user = dao.getUserInfoByUserName(username);
        //username == password 实例的地址是否相同·
        return user.getPassword().equals(password);//值·比较
    }
}
