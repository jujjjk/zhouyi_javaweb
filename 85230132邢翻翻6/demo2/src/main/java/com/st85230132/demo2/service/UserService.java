package com.st85230132.demo2.service;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;

import java.util.List;

public class  UserService {
    private UserDao dao;



    public List<UserInfo> getUsers() {
        return users;
    }

    public void setUsers(List<UserInfo> users) {
        this.users = users;
    }
    private List<UserInfo> users;

    public UserService(UserDao userDao) {this.dao = userDao;}

    public  UserService(){

    }

    public UserDao getDao() {
        return dao;
    }

    public void setDao(UserDao dao) {
        this.dao = dao;
    }

    public boolean login(String username, String password){
        //username==password;

        //UserDaoForMysql dao=new UserDaoForMysql();
        //UserDaoForOracle dao=new UserDaoForOracle();
        UserInfo user=dao.getUserInfoByUserName(username);


        //String passwordFromDb=dao.getUserPassword(username);
        return user.getPassword().equals(password);
    }
}
