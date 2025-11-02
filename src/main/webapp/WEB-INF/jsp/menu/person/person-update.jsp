<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Меню обновления пользователя</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление данных пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${empty person}">
                        <h3>Выберите необходимое действие:</h3>
                        <form action="${pageContext.request.contextPath}/api/V1/main-person/update/${currentPersonDto.personId}" method="get">
                            <button type="submit">Обновить данные пользователя</button>
                        </form>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/main-person/update-password" method="get">
                            <button type="submit">Обновить пароль пользователя</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/main-person" method="get">
                            <button type="submit">Вернуться назад</button>
                        </form>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/logout" method="get">
                            <button type="submit">Выйти из системы</button>
                        </form>
                    </c:when>

                    <c:otherwise>
                        <h3>Обновление данных пользователя:</h3>
                        <form action="${pageContext.request.contextPath}/api/V1/main-person/update" method="post">
                            <input type="hidden" name="personId" value="${currentPersonDto.personId}"/>
                            <div>
                                <label>Имя:
                                    <input type="text" name="firstName" value="${currentPersonDto.firstName}" required/>
                                </label>
                                <c:if test="${not empty warns['firstName']}">
                                    <c:forEach var="message" items="${warns['firstName']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <div>
                                <label>Фамилия:
                                    <input type="text" name="lastName" value="${currentPersonDto.lastName}" required/>
                                </label>
                                <c:if test="${not empty warns['lastName']}">
                                    <c:forEach var="message" items="${warns['lastName']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <div>
                                <label>Email:
                                    <input type="email" name="email" value="${currentPersonDto.email}" required/>
                                </label>
                                <c:if test="${not empty warns['email']}">
                                    <c:forEach var="message" items="${warns['email']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/main-person/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
