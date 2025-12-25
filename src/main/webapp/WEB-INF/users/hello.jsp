<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Добро пожаловать!</title>
</head>
<body>
<h1>Вы авторизованы!</h1>
<form method="post" action="${pageContext.request.contextPath}/hello">
    <button type="submit">Далее</button>
</form>
</body>
</html>