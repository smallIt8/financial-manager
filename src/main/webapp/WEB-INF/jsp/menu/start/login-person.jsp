<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Аутентификация</title>
        <style>
            .warnMessage {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
        <div style="text-align: center;">
            <h1>Вход в личный кабинет</h1>
            <form action="${pageContext.request.contextPath}/api/V1/starts/logins" method="post">
                <div>
                    <label for="userName">Логин:
                        <input type="text" name="userName" id="userName" required/>
                    </label>
                </div>
                <br/>
                <div>
                    <label for="password">Пароль:
                        <input type="password" name="password" id="password" required/>
                    </label>
                </div>
                <br/>
                <button type="submit">Войти</button>
            </form>
            <p>Не зарегистрированы?
                <a href="${pageContext.request.contextPath}/api/V1/starts/registrations">Регистрация</a>
            </p>
        </div>
    </body>
</html>
