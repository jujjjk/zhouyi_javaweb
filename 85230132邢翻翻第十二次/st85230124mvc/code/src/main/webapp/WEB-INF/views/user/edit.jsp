<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/WEB-INF/layouts/header.jsp"/>

<h2>✏️ 编辑用户</h2>

<form action="<c:url value='/user/update'/>" method="post" class="user-form">
    <input type="hidden" name="originalUsername" value="${user.username}"/>

    <div class="form-group">
        <label for="username">用户名：</label>
        <input type="text" id="username" name="username" class="form-control" required
               value="${user.username}"/>
    </div>
    <div class="form-group">
        <label for="password">密码：</label>
        <input type="password" id="password" name="password" class="form-control" required
               value="${user.password}"/>
    </div>
    <div class="form-group">
        <label for="userState">状态：</label>
        <select id="userState" name="userState" class="form-control">
            <option value="正常" ${user.userState == '正常' ? 'selected' : ''}>正常</option>
            <option value="冻结" ${user.userState == '冻结' ? 'selected' : ''}>冻结</option>
        </select>
    </div>
    <div class="form-group">
        <label for="email">邮箱：</label>
        <input type="email" id="email" name="email" class="form-control"
               value="${user.email}"/>
    </div>
    <div class="form-group">
        <label for="age">年龄：</label>
        <input type="number" id="age" name="age" class="form-control"
               value="${user.age}" min="1" max="150"/>
    </div>
    <div class="form-actions">
        <button type="submit" class="btn btn-primary">💾 更新</button>
        <a href="<c:url value='/user/list'/>" class="btn btn-default">↩ 返回</a>
    </div>
</form>

<jsp:include page="/WEB-INF/layouts/footer.jsp"/>
