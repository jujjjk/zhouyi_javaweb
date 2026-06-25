package com.st85230132.demo2.web;

import com.st85230132.demo2.service.UserService;
import com.st85230132.demo2.service.dao.UserDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class ServiceFactory {

    public static ServiceFactory Instance(){
        return new ServiceFactory();
    }

    public UserService getUserService(){

//        UserDao dao=new UserDaoForMysql();
     /*   ApplicationContext appcm =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");
        UserDao dao = (UserDao)appcm.getBean("userDao");
*/


        UserService service = (UserService)(ApplicationFactory.getContext())
                .getBean( "userDao");
        return service;
   //     return new UserService(DaoFactory.instance().getUserDao());

    }
}