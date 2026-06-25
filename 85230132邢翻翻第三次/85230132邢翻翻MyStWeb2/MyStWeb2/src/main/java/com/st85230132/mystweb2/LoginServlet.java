package com.st85230132.mystweb2;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req,
                         javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        resp.setContentType("text/html");
        java.io.PrintWriter out = resp.getWriter();
        /*out.println("<html><body>");
        out.println("<h1>Hello servlet!</h1>");
        out.println("</body></html>");*/

        out.println("123456");

    }
    @Override
    protected void  doPost(javax.servlet.http.HttpServletRequest req,
                           javax.servlet.http.HttpServletResponse resp)
            throws javax.servlet.ServletException, java.io.IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if(username.equals(password)){

            resp.sendRedirect("./index.jsp");

        }else{
            resp.sendRedirect("./login.html");
        }


    }
}