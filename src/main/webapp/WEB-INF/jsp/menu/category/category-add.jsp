<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
<head>
    <title>Создание категории</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Создание новой категории:</h1>
            <form action="${pageContext.request.contextPath}/api/V1/categories/add" method="post">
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
                <div>
                    <label>Тип категории:
                        <select name="type" id="type" >
                            <option value="EXPENSE" ${category.type == 'EXPENSE' ? 'selected' : ''}>Расходная</option>
                            <option value="INCOME" ${category.type == 'INCOME' ? 'selected' : ''}>Приходная</option>
                        </select>
                    </label>
                </div>
                <br/>
                <button type="submit">Создать</button>
            </form>
            <br/>
            <br/>
            <c:choose>
                <c:when test="${not empty returnAfterCategory}">
                    <a href="${returnAfterCategory}">
                        <button type="button">Отмена</button>
                    </a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/api/V1/categories">
                        <button type="button">Отмена</button>
                    </a>
                </c:otherwise>
            </c:choose>
        </div>
    </body>
</html>
