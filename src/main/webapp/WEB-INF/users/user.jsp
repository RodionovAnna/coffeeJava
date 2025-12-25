<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Главная</title>
</head>
<body>
<div class="container">
    <h1>Здравствуйте, ${sessionScope.login}!</h1>

    <c:if test="${not empty requestScope.actions}">
        <p>Вы можете:</p>
        <ul>
            <c:forEach items="${requestScope.actions}" var="action">
                <li>${action}</li>
            </c:forEach>
        </ul>
    </c:if>

    <form action="${pageContext.request.contextPath}/coffee" method="get">
        <button type="submit">Перейти к записям о кофе</button>
    </form>

    <form action="${pageContext.request.contextPath}/logout" method="post">
        <button type="submit" class="logout">Выйти</button>
    </form>
</div>
</body>
</html>