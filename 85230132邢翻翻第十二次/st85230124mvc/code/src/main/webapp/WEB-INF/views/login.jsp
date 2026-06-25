<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>用户登录 - Spring MVC Demo</title>
    <link rel="stylesheet" href="<c:url value='/static/css/style.css'/>">
</head>
<body class="login-body">
    <div class="login-container">
        <div class="login-box">
            <h2>🔐 用户登录</h2>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <form action="<c:url value='/login'/>" method="post">
                <div class="form-group">
                    <label for="username">用户名</label>
                    <input type="text" id="username" name="username" class="form-control"
                           value="${username}" required placeholder="请输入用户名"/>
                </div>
                <div class="form-group">
                    <label for="password">密码</label>
                    <input type="password" id="password" name="password" class="form-control"
                           required placeholder="请输入密码"/>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary btn-block">登 录</button>
                </div>
            </form>

            <div class="login-footer">
                <p>测试账号：admin / 123456</p>
            </div>
        </div>
    </div>
</body>
</html>
