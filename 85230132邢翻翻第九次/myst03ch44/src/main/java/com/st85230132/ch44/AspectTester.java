package com.st85230132.ch44;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AspectTester {
    private static ApplicationContext appcn;
    public static void main(String[] args) {
        ApplicationContext appcn =
                new ClassPathXmlApplicationContext("applicationContext.xml");
        TestDao dao = (TestDao) appcn.getBean("testDao");
        dao.save();
        System.out.println("--------------");

        dao.delete();
        System.out.println("--------------");
    }
}
