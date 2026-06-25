<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/WEB-INF/layouts/header.jsp"/>

<h2>👥 用户列表</h2>

<div class="toolbar">
    <a href="<c:url value='/user/add'/>" class="btn btn-primary">➕ 新增用户</a>
</div>

<table class="data-table">
    <thead>
        <tr>
            <th>用户名</th>
            <th>状态</th>
            <th>邮箱</th>
            <th>年龄</th>
            <th>操作</th>
        </tr>
    </thead>
    <tbody>
        <c:choose>
            <c:when test="${not empty users}">
                <c:forEach items="${users}" var="user" varStatus="status">
                    <tr class="${status.index % 2 == 0 ? 'even' : 'odd'}">
                        <td>${user.username}</td>
                        <td>
                            <c:choose>
                                <c:when test="${user.userState == '正常'}">
                                    <span class="badge badge-success">${user.userState}</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge badge-danger">${user.userState}</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>${user.email}</td>
                        <td>${user.age}</td>
                        <td>
                            <a href="<c:url value='/user/edit/${user.username}'/>" class="btn btn-sm btn-info">编辑</a>
                            <a href="<c:url value='/user/delete/${user.username}'/>"
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('确定删除用户【${user.username}】吗？');">删除</a>
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="6" class="empty-msg">暂无用户数据</td>
                </tr>
            </c:otherwise>
        </c:choose>
    </tbody>
</table>

<jsp:include page="/WEB-INF/layouts/footer.jsp"/>
