<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Выход</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/signup" method="Post">
    <label>
        <input type="text" name="login" value="enter login">
    </label>
    <label>
        <input type="password" name="password" value="enter password">
    </label>
</form>
</body>
</html>