<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Spring MVC Demo - 用户管理</title>
    <link rel="stylesheet" href="<c:url value='/static/css/style.css'/>">
</head>
<body>
    <!-- ==================== 顶部导航栏 ==================== -->
    <div id="header">
        <div class="header-inner">
            <h1 class="logo">Spring MVC Demo</h1>
            <nav class="top-nav">
                <a href="<c:url value='/user/list'/>">用户列表</a>
                <a href="<c:url value='/user/add'/>">新增用户</a>
            </nav>
            <div class="user-info">
                <span>👤 ${loginUser.username}</span>
                <a href="<c:url value='/logout'/>" class="logout-link">退出</a>
            </div>
        </div>
    </div>

    <!-- ==================== 主布局容器 ==================== -->
    <div id="container">
        <!-- 侧边栏 -->
        <div id="sidebar">
            <h3>功能菜单</h3>
            <ul class="side-menu">
                <li><a href="<c:url value='/user/list'/>">📋 用户列表</a></li>
                <li><a href="<c:url value='/user/add'/>">➕ 新增用户</a></li>
            </ul>
            <div class="side-info">
                <h4>技术栈</h4>
                <ul>
                    <li>Spring MVC 5.3</li>
                    <li>JdbcTemplate</li>
                    <li>JSP + JSTL</li>
                    <li>MySQL</li>
                    <li>Tomcat 8</li>
                </ul>
            </div>
        </div>

        <!-- 主内容区域开始 -->
        <div id="content">
