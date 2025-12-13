<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Удаление финансовой цели</title>
        <style>
            .warningMessage {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <div style="text-align: left;">
            <div>
                <c:choose>
                    <c:when test="${not empty financialGoals}">
                        <h1 style="text-align: center;">Удаление данных долгосрочных финансовых целей пользователя:
                            <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
                        <h3>Выберите долгосрочную финансовую цель для удаления:</h3>
                        <c:forEach var="financialGoal" items="${financialGoals}">
                            <div class="financialGoal-box">
                                <p>${financialGoal.financialGoalName} | ${financialGoal.targetAmount} | ${financialGoal.endDate}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/financial-goals/delete/${financialGoal.financialGoalId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Удалить</button>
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
                    </c:when>

                    <c:otherwise>
                        <div style="text-align: center;">
                            <h1>Удаление долгосрочной финансовой цели:
                                <span style="color: orange;">${financialGoal.financialGoalName}</span>
                                пользователя: <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
                            <c:if test="${not empty warningMessage}">
                                <p class="warningMessage">${warningMessage}</p>
                            </c:if>
                            <form action="${pageContext.request.contextPath}/api/V1/financial-goals/delete" method="post">
                                <input type="hidden" name="financialGoalId" value="${financialGoal.financialGoalId}"/>
                                <button type="submit" style="background-color: red; color: white;">Удалить</button>
                            </form>
                            <form action="${pageContext.request.contextPath}/api/V1/financial-goals/delete" method="get">
                                <button type="submit">Отмена</button>
                            </form>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
