package com.st85230132.demo2.web;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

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

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        /*if(username == password){

        }*/
        /*ServiceFactory factory=new ServiceFactory();
        UserService service=factory.getUserService();*/
        if(ServiceFactory.Instance().getUserService().login(username,password)){

            response.sendRedirect("./index.jsp");
        }else {
            response.sendRedirect("./login.html");
        }
    }

}
