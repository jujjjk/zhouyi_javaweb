package com.st85230132.demo2.web;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.PropertiesBeanDefinitionReader;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

public class AppContextFactory {
    private static ApplicationContext appcn = null;

    public static ApplicationContext getContext() {
        if (null == appcn) {
            appcn = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        }
        return appcn;
    }
    // 这里改成了你要的方法名：getApplicationContext()
    public static ApplicationContext getApplicationContext(){
        if (null == appcn){
            GenericApplicationContext ga = new GenericApplicationContext();
            XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader((BeanDefinitionRegistry)ga);
            reader.loadBeanDefinitions( "ApplicationContext.xml");
            PropertiesBeanDefinitionReader preader = new PropertiesBeanDefinitionReader(ga);
            preader.loadBeanDefinitions("appContext.properties");
            ga.refresh();
            appcn = ga;
        }
        return appcn;
    }

    public static BeanFactory getBeanFactory(){
        BeanFactory bf = new DefaultListableBeanFactory();
        XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader((BeanDefinitionRegistry)bf);
        reader.loadBeanDefinitions( "ApplicationContext.xml" );
        return bf;
    }

}