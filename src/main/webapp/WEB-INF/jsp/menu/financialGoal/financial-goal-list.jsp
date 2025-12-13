<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Список финансовых целей</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Список долгосрочных финансовых целей пользователя
                <span style="color: blue;">${currentPersonDto.fullName}</span>:</h1>
            <div>
                <c:forEach var="financialGoal" items="${financialGoals}">
                    <div class="financialGoal-box">
                        <p>${financialGoal.financialGoalName} | ${financialGoal.targetAmount} | ${financialGoal.endDate}</p>
                        <form action="${pageContext.request.contextPath}/api/V1/financial-goals/update/${financialGoal.financialGoalId}"
                              method="get" style="display:inline;">
                            <button type="submit">Обновить</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/api/V1/financial-goals/delete/${financialGoal.financialGoalId}"
                              method="get" style="display:inline;">
                            <button type="submit" style="background-color:red; color:white;">Удалить</button>
                        </form>
                    </div>
                </c:forEach>
                <br/>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/financial-goals" method="get">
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
