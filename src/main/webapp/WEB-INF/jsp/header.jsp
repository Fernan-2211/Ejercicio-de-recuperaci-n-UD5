<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Filmografía</title>
    <!-- El CSS se sigue sirviendo desde static -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>

<nav class="navbar">
    <a href="${pageContext.request.contextPath}/" class="navbar-brand">
        <span>Filmografía</span>
    </a>
    <ul class="navbar-nav">
        <li><a href="${pageContext.request.contextPath}/" id="nav-inicio">Inicio</a></li>
        <li><a href="${pageContext.request.contextPath}/info" id="nav-info">Info</a></li>
        <li><a href="${pageContext.request.contextPath}/consultar" id="nav-consultar">Consultar</a></li>
        <li><a href="${pageContext.request.contextPath}/login" id="nav-login">Login</a></li>
    </ul>
</nav>
