<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Список категорий</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Список категорий пользователя <span style="color: blue;">${currentPersonDto.fullName}</span>:</h1>
            <div>
                <c:forEach var="category" items="${categories}">
                    <div class="category-box">
                        <p>${category.categoryName} | ${category.type.typeName}</p>
                        <form action="${pageContext.request.contextPath}/api/V1/categories/update/${category.categoryId}"
                              method="get" style="display:inline;">
                            <button type="submit">Обновить</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/api/V1/categories/delete/${category.categoryId}"
                              method="get" style="display:inline;">
                            <button type="submit" style="background-color:red; color:white;">Удалить</button>
                        </form>
                    </div>
                </c:forEach>
                <br/>
                <br/>
                <form action="${pageContext.request.contextPath}/api/V1/categories" method="get">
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
            </div>
        </div>
    </body>
</html>
