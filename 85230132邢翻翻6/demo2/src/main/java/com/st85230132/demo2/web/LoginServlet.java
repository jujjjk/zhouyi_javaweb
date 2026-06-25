package com.st85230132.demo2.web;

import com.st85230132.demo2.domain.UserInfo;
import com.st85230132.demo2.service.UserService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.util.List;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest request,
                         javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        response.setContentType("text/html");
        java.io.PrintWriter out = response.getWriter();
        /*out.println("<html><body>");
        out.println("<h1>Hello, servlet!</h1>");
        out.println("</body></html>");*/
        out.println("123456");

    }

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest request,
                          javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException {
        AppContextFactory.getApplicationContext();

        String username = request.getParameter("username");
        String password = request.getParameter("password");


        UserService service = ServiceFactory.Instance().getUserService();
        if(service.login(username,password)){
            response.sendRedirect("./index.jsp");
        }else {
            response.sendRedirect("./login.html");
        }
        UserService u1=(UserService) AppContextFactory.getApplicationContext().getBean("userService");
        List< UserInfo> users1=u1.getUsers();
    }


}
