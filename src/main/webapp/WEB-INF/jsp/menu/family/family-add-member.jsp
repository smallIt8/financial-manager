<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Выбор семейной группы для добавления пользователя</title>
        <style>
            .warningMessage {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Добавление нового участника в семейную группу пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty families}">
                        <h3>Выберите семейную группу для добавления:</h3>
                        <c:forEach var="family" items="${families}">
                            <div class="family-box">
                                <p>${family.familyName}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/families/member/${family.familyId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Добавить участника</button>
                                </form>
                            </div>
                        </c:forEach>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/families" method="get">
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
                        <h3>Добавление пользователя в семейную группу:
                            <span style="color: orange;">${family.familyName}</span></h3>
                        <c:if test="${not empty warningMessage}">
                            <p class="warningMessage">${warningMessage}</p>
                        </c:if>
                        <form action ="${pageContext.request.contextPath}/api/V1/families/member" method="post">
                            <input type="hidden" name="familyId" value="${family.familyId}"/>
                            <div>
                                <label>Укажите email нового участника:
                                    <input type="text" name="email" value="${email}" required/>
                                </label>
                                <c:if test="${not empty warns['email']}">
                                    <c:forEach var="message" items="${warns['email']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <button type="submit">Добавить</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/families/member" method="get">
                            <button type="submit">Отмена</button>
                        </form>

                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
