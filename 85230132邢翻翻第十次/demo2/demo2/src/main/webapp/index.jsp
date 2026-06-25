<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1>hello 85230132</h1>

<%
    int counter = 10;
    String result = "";
    for(int index=0 ; index<counter; index++){
        result += "<li> index=" + index + "</li>";
    }

%>
<ul>
    <%=result %>
</ul>
<ul>
    <%
        for(int index=0 ; index<counter; index++){
    %>
    <li> index= <%=index %> </li>
    <%
        }
    %>

</ul>

<%
    ServletContext ctx =request.getServletContext();
    Integer count = (Integer) ctx.getAttribute("onlineCount");
%>
<h1>当前在线人数：<%=count %></h1>
</body>
</html>