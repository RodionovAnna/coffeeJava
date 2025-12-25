<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Вход</title>
</head>
<body>
<h2>Вход</h2>
<form method="post" action="${pageContext.request.contextPath}/login">
    <p>
        <label>Логин</label><br/>
        <input type="text" name="login" required>
    </p>
    <p>
        <label>Пароль</label><br/>
        <input type="password" name="password" required>
    </p>
    <button type="submit">Войти</button>
</form>
<%
    String error = (String) request.getAttribute("error");
    if (error != null && !error.isEmpty()) {
%>
<p style="color: red;"><%= error %>
</p>
<%
    }
%>
<form action="${pageContext.request.contextPath}/registration" method="get">
    <button type="submit">Зарегистрироваться</button>
</form>
</body>
</html>