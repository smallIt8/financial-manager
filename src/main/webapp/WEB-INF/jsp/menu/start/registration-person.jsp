<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Регистрация</title>
    </head>
    <body>
        <div style="text-align: center;">
            <h1>Регистрация нового пользователя</h1>
            <form action="${pageContext.request.contextPath}/api/V1/starts/registrations" method="post">
                <div style="text-align: left; display: inline-block;">
                    <label for="userName">Логин:</label>
                        <input type="text" name="userName" id="userName" required/>

                    <c:if test="${not empty warns['userName']}">
                        <c:forEach var="message" items="${warns['userName']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label for="password">Пароль:
                        <input type="password" name="password" id="password" required/>
                    </label>
                    <c:if test="${not empty warns['password']}">
                        <c:forEach var="message" items="${warns['password']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label for="firstName">Имя:
                        <input type="text" name="firstName" id="firstName" required/>
                    </label>
                    <c:if test="${not empty warns['firstName']}">
                        <c:forEach var="message" items="${warns['firstName']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label for="lastName">Фамилия:
                        <input type="text" name="lastName" id="lastName" required/>
                    </label>
                    <c:if test="${not empty warns['lastName']}">
                        <c:forEach var="message" items="${warns['lastName']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label for="email">Email:
                        <input type="email" name="email" id="email" required/>
                    </label>
                    <c:if test="${not empty warns['email']}">
                        <c:forEach var="message" items="${warns['email']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <button type="submit">Зарегистрироваться</button>
            </form>
            <p>Зарегистрированы?
                <a href="${pageContext.request.contextPath}/api/V1/starts/logins">Войти</a>
            </p>
        </div>
    </body>
</html>
