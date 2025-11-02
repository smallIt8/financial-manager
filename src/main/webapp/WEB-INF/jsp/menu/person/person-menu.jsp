<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Кабинет пользователя</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Кабинет пользователя: <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <h3>Выберите необходимое действие:</h3>
            <div>
                <form action="${pageContext.request.contextPath}/api/V1/transactions" method="get">
                    <button type="submit">Транзакции</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/categories" method="get">
                    <button type="submit">Категории</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/budgets" method="get">
                    <button type="submit">Бюджет</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/financial-goals" method="get">
                    <button type="submit">Долгосрочные финансовые цели</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families" method="get">
                    <button type="submit">Семейные группы</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/main-person/update" method="get">
                    <button type="submit">Обновить пользователя</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/main-person/delete" method="get">
                    <button type="submit">Удалить учетную запись пользователя</button>
                </form>
                <br/>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/logout" method="get">
                    <button type="submit">Выйти из системы</button>
                </form>
            </div>
        </div>
    </body>
</html>
