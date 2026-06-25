<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title></title>
</head>
<body>

<%
    int counter=10;
    String resuslt="";
    for(int index=0;index<counter;index++){
        resuslt+="<li> index="+index+"</li>";
    }
%>
<ul>
    <%=resuslt %>
</ul>

<ul>
    <%
        for(int index=0;index<counter;index++){
    %>
    <li>index=<%=index%></li>
    <%
        }
    %>

</ul>

<%
    ServletContext ctx = request.getServletContext();
    Integer count = (Integer) ctx.getAttribute("onlineCount");
%>

<h1>当前在线人数:<%=count %></h1>
</body>
</html>