package com.st85230132.demo2.web;

import com.st85230132.demo2.dao.UserDaoForMysql;
import com.st85230132.demo2.service.dao.UserDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DaoFactory {

    public static DaoFactory instance(){
        return new DaoFactory();
    }

    public UserDao getUserDao(){
       // ApplicationContext appcn =
         //       new ClassPathXmlApplicationContext( "ApplicationContext.xml");
        UserDao dao = (UserDao)(ApplicationFactory.getContext().getBean(  "userDao"));
    return dao;
    }
}
