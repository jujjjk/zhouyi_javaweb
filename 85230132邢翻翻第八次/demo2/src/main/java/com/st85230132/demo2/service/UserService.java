package com.st85230132.demo2.service;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.dao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

public class  UserService {

    /*@Autowired
    @Qualifier("mysqlUserDao")*/

    private UserDao dao;
    private UserService service;
    private UserInfo user;
    private List<UserInfo> userList;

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

    public UserInfo getUser() {
        UserInfo user = null;
        return user; }

    public void setUser(UserInfo user) { this.user = user; }

    public List<UserInfo> getUserList() {
        List<UserInfo> userList = List.of();
        return userList;
    }

    public void setUserList(List<UserInfo> userList) { this.userList = userList; }
}
