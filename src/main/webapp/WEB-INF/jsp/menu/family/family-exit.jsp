<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Выбор семейной группы для выхода</title>
        <style>
            .warningMessage {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Выход из семейной группы пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty families}">
                        <h3>Выберите семейную группу для выхода:</h3>
                        <c:forEach var="family" items="${families}">
                            <div class="family-box">
                                <p>${family.familyName}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/families/exit/${family.familyId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Покинуть группу</button>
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
                        <div style="text-align: center;">
                            <h1>Выход из семейной группы: <span style="color: orange;">${family.familyName}</span></h1>
                            <c:if test="${not empty warningMessage}">
                                <p class="warningMessage">${warningMessage}</p>
                            </c:if>
                            <form action="${pageContext.request.contextPath}/api/V1/families/exit" method="post">
                                <input type="hidden" name="familyId" value="${family.familyId}"/>
                                <button type="submit" style="background-color: red; color: white;">Покинуть</button>
                            </form>
                            <form action="${pageContext.request.contextPath}/api/V1/families/exit" method="get">
                                <button type="submit">Отмена</button>
                            </form>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
