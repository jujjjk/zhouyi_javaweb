package com.st85230132.demo2.service;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;

public class UserService {
    private UserDao dao;

    public UserService(UserDao userDao) {this.dao = userDao;}


    public boolean login(String username,String password){
        //username==password;

        //UserDaoForMysql dao=new UserDaoForMysql();
        //UserDaoForOracle dao=new UserDaoForOracle();
        UserInfo user=dao.getUserInfoByUserName(username);


        //String passwordFromDb=dao.getUserPassword(username);
        return user.getPassword().equals(password);
    }
}
