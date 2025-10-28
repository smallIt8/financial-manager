<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Список бюджетов</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Список бюджетов пользователя
                <span style="color: blue;">${currentPersonDto.fullName}</span>:</h1>
            <div>
                <c:forEach var="budget" items="${budgets}">
                    <div class="budget-box">
                        <p>${budget.budgetName}</p>
                        <form action="${pageContext.request.contextPath}/api/V1/budgets/update/${budget.budgetId}"
                              method="get" style="display:inline;">
                            <button type="submit">Обновить</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/api/V1/budgets/delete/${budget.budgetId}"
                              method="get" style="display:inline;">
                            <button type="submit" style="background-color:red; color:white;">Удалить</button>
                        </form>
                    </div>
                </c:forEach>
                <br/>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/budgets" method="get">
                    <button type="submit">Вернуться назад</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/main-person" method="get">
                    <button type="submit">Вернуться в главное меню</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/logout" method="get">
                    <button type="submit">Выйти из системы</button>
                </form>
            </div>
        </div>
    </body>
</html>
