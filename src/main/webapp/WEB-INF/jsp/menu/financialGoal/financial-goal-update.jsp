<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Выбор финансовой цели для обновления</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление долгосрочной финансовой цели:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty financialGoals}">
                        <h3>Выберите долгосрочную финансовую цель для обновления:</h3>
                        <c:forEach var="financialGoal" items="${financialGoals}">
                            <div class="financialGoal-box">
                                <p>${financialGoal.financialGoalName} | ${financialGoal.targetAmount} | ${financialGoal.endDate}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/financial-goals/update/${financialGoal.financialGoalId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Обновить</button>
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
                        <h3>Обновление долгосрочной финансовой цели:
                            <span style="color: orange;">${financialGoal.financialGoalName}</span></h3>
                        <form action="${pageContext.request.contextPath}/api/V1/financial-goals/update" method="post">
                            <input type="hidden" name="financialGoalId" value="${financialGoal.financialGoalId}"/>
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
                                    <input type="number" name="targetAmount" value="${financialGoal.targetAmount}" step="0.01" min="0.01" required/>
                                </label>
                                <c:if test="${not empty warns['targetAmount']}">
                                    <c:forEach var="message" items="${warns['targetAmount']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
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
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/financial-goals/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
