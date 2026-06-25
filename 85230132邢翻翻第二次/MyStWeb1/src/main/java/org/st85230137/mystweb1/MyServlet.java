package org.st85230137.mystweb1;


//@WebServlet(name = "MyServlet", urlPatterns = {"/MyServlet"})
public class MyServlet extends javax.servlet.http.HttpServlet{
    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest request,
                         javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException{
        response.setContentType("text/html");
        java.io.PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + "Hello World!" + "</h1>");
        out.println("</body></html>");
    }
    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest request,
                          javax.servlet.http.HttpServletResponse response)
            throws javax.servlet.ServletException, java.io.IOException{
        doGet(request, response);
    }
}
