<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Обновление категории</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление имени категории пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty categories}">
                        <c:forEach var="category" items="${categories}">
                            <div class="category-box">
                                <p>${category.categoryName} | ${category.type.typeName}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/categories/update/${category.categoryId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Обновить</button>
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
                    </c:when>

                    <c:otherwise>
                        <h3>Обновление категории: <span style="color: orange;">${category.categoryName}</span></h3>
                        <form action="${pageContext.request.contextPath}/api/V1/categories/update" method="post">
                            <input type="hidden" name="categoryId" value="${category.categoryId}"/>
                            <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                            <div>
                                <label>Имя категории:
                                    <input type="text" name="categoryName" value="${category.categoryName}" required/>
                                </label>
                                <c:if test="${not empty warns['categoryName']}">
                                    <c:forEach var="message" items="${warns['categoryName']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/categories/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
