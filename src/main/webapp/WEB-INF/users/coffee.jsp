<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="entity.coffee" %>

<html>
<head>
    <title>К О Ф Е</title>
</head>
<body>
<% if (request.getAttribute("error") != null) { %>
<div style="color: red; padding: 10px; border: 1px solid red; margin-bottom: 15px;">
    Ошибка: <%= request.getAttribute("error") %>
</div>
<% } %>
<header>
    <h1>Кофе</h1>
</header>

<div class="container">

    <form class="search" action="<%= request.getContextPath() + "/coffee" %>" method="get">
        <input type="text" name="search" placeholder="Поиск по типу"
               value="<%=request.getParameter("search") != null ? request.getParameter("search") : ""%>">
        <button type="submit" name="action" value="search">Поиск</button>
        <button type="reset" onclick="window.location.href = '<%=request.getContextPath() + "/coffee"%>';">Прервать
            поиск
        </button>
    </form>

    <table>
        <thead>
        <tr>
            <th>Тип</th>
            <th>Интенсивность</th>
            <th>Действия</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<coffee> coffeeList = (List<coffee>) request.getAttribute("coffeeList");
            if (coffeeList != null) {
                for (coffee coffee : coffeeList) {
        %>
        <tr>
            <td><%= coffee.getTypeCoffee() %>
            </td>
            <td><%= coffee.getIntensity() %>
            </td>
            <td>

                <form action="${pageContext.request.contextPath}/coffee" method="post" style="display: inline;">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="<%= coffee.getId() %>">
                    <div class="form-group">
                        Тип<br/>
                        <input type="text" name="typeCoffee" value="<%= coffee.getTypeCoffee() %>" required>
                    </div>
                    <div class="form-group">
                        Интенсивность<br/>
                        <input type="number" step="0.01" name="intensity" value="<%= coffee.getIntensity() %>" required>
                    </div>
                    <button type="submit" class="edit-button">Сохранить</button>
                </form>


                <form action="<%=request.getContextPath() + "/coffee"%>" method="post" style="display: inline;">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="<%= coffee.getId() %>">
                    <button type="submit" class="delete-button"
                            onclick="return confirm('Удалить?')">Удалить
                    </button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>


    <form action="<%= request.getContextPath() + "/coffee" %>" method="post">
        <input type="hidden" name="action" value="add">
        <div class="form-group">
            <br/><br/>Тип<br/>
            <input type="text" name="coffee" required
                   placeholder="Арабика, Робуста, Либерика"
                   value="${empty param.typeCoffee ? '' : param.typeCoffee}">
        </div>
        <div class="form-group">
            <br/><br/>Интенсивность<br/>
            <input type="number" step="1" name="intensity" min="1" max="10" required
                   value="${empty param.intensity ? 10:param.intensity}">
        </div>
        <button type="submit" class="add-button">Добавить</button>
    </form>

    <form action="<%= request.getContextPath() + "/logout" %>" method="post">
        <button type="submit" class="logout-button">Выйти</button>
    </form>

</div>
</body>
</html>