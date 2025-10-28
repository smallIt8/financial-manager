<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
<head>
    <title>Меню семейной группы</title>
</head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Меню семейной группы пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span>
            </h1>
            <h3>Выберите необходимое действие:</h3>
            <div>
                <form action="${pageContext.request.contextPath}/api/V1/families/add" method="get">
                    <button type="submit">Создать семейную группу</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/exit" method="get">
                    <button type="submit">Покинуть семейную группу</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/member" method="get">
                    <button type="submit">Добавить пользователя в семейную группу</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/remove" method="get">
                    <button type="submit">Удалить пользователя из семейной группы</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/update" method="get">
                    <button type="submit">Список семейных групп для обновления</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/delete" method="get">
                    <button type="submit">Список семейных групп для удаления</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/list" method="get">
                    <button type="submit">Просмотреть список семейных групп</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/families/joined" method="get">
                    <button type="submit">Просмотреть список семейных групп, в которых состоит пользователь</button>
                </form>
                <br/>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/main-person" method="get">
                    <button type="submit">Вернуться в главное меню</button>
                </form>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/logout" method="get">
                    <button type="submit">Выйти из системы</button>
                </form>
            </div>
        </div>
    </body>
</html>
