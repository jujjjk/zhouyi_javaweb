package com.st85230132.mystweb2.web;

import com.st85230132.mystweb2.dao.UserDaoForMysql;
import com.st85230132.mystweb2.service.dao.UserDao;

public class DaoFactory {
    public static DaoFactory Instance(){
        return new DaoFactory();
    }

    public UserDao getUserDao(){
        return new UserDaoForMysql();
    }
}
