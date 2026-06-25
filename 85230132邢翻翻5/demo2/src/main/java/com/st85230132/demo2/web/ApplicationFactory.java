package com.st85230132.demo2.web;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationFactory {
    private static ApplicationContext appcn=null;

    public static ApplicationContext getContext(){
        if (null == appcn){
            appcn =
                    new ClassPathXmlApplicationContext( "ApplicationContext.xml");

        }
        return appcn;
    }
}
