<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Обновление данных пользователя</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление данных пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <h3>Обновление пароля пользователя:</h3>
            <form action="${pageContext.request.contextPath}/api/V1/main-person/update-password" method="post">
                <input type="hidden" name="personId" value="${currentPersonDto.personId}"/>
                <div>
                    <label for="password">Новый пароль:
                        <input type="password" name="password" id="password" required/>
                    </label>
                    <c:if test="${not empty warns['password']}">
                        <c:forEach var="message" items="${warns['password']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <button type="submit">Сохранить пароль</button>
            </form>
            <br/>
            <form action="${pageContext.request.contextPath}/api/V1/main-person/update" method="get">
                <button type="submit">Отмена</button>
            </form>
        </div>
    </body>
</html>
