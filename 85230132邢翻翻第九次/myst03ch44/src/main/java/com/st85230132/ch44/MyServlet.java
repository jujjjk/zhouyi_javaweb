package com.st85230132.ch44;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/mytest")
public class MyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        ApplicationContext appcn =
        new ClassPathXmlApplicationContext("applicationContext.xml");

        TestDao dao = (TestDao) appcn.getBean("testDao");

        dao.save();
        System.out.println("--------------");

        dao.delete();
        System.out.println("--------------");

        out.println("AOP 执行完成！123456");
    }
}