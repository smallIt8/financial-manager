<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Создание финансовой цели</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Создание новой долгосрочной финансовой цели:</h1>
            <form action="${pageContext.request.contextPath}/api/V1/financial-goals/add" method="post">
                <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                <div>
                    <label>Имя долгосрочной финансовой цели:
                        <input type="text" name="financialGoalName" value="${financialGoal.financialGoalName}" required/>
                    </label>
                    <c:if test="${not empty warns['financialGoalName']}">
                        <c:forEach var="message" items="${warns['financialGoalName']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label>Цель:
                        <input type="number" name="targetAmount" step="1" min="1"
                               value="${financialGoal.targetAmount}" required/>
                    </label>
                    <c:if test="${not empty warns['targetAmount']}">
                        <c:forEach var="message" items="${warns['targetAmount']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label>Конечная дата накопления:
                        <input type="date" name="endDate" value="${financialGoal.endDate}" required/>
                    </label>
                    <c:if test="${not empty warns['endDate']}">
                        <c:forEach var="message" items="${warns['endDate']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <button type="submit">Создать</button>
            </form>
            <br/>
            <br/>
            <form action="${pageContext.request.contextPath}/api/V1/financial-goals" method="get">
                <button type="submit">Отмена</button>
            </form>
        </div>
    </body>
</html>
