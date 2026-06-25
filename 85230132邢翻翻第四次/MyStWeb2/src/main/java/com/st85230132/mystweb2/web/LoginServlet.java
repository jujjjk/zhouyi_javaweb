package com.st85230132.mystweb2.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        java.io.PrintWriter out = resp.getWriter();
        /*out.println("<html><body>");
        out.println("<h1>Hello servlet!</h1>");
        out.println("</body></html>");*/

        out.println("123456");

    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

//        ServiceFactory factory = new ServiceFactory();
//        UserService service = factory.getUserService();

        if(ServiceFactory.Instance().getUserService().login(username,password)){

            resp.sendRedirect("./index.jsp");

        }else{
            resp.sendRedirect("./login.html");
        }


    }
}
