<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
<head>
    <title>Добавление бюджета</title>
</head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Установить бюджет на категорию:</h1>
            <form action="${pageContext.request.contextPath}/api/V1/budgets/add" method="post">
                <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                <div>
                    <label>Имя бюджета:
                        <input type="text" name="budgetName" value="${budget.budgetName}" required/>
                    </label>
                    <c:if test="${not empty warns['budgetName']}">
                        <c:forEach var="mesage" items="${warns['budgetName']}">
                            <span style="color: red;">${mesage}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <c:choose>
                        <c:when test="${not empty categories}">
                            <label>Категория:
                                <select name="categoryId" required>
                                    <c:forEach var="category" items="${categories}">
                                        <option value="${category.categoryId}"
                                                <c:if test="${budget.categoryDto.categoryId eq category.categoryId}">selected</c:if>>
                                            ${category.categoryName}
                                        </option>
                                    </c:forEach>
                                </select>
                            </label>
                            <c:if test="${not empty warns['categoryDto']}">
                                <c:forEach var="message" items="${warns['categoryDto']}">
                                    <span style="color: red;">${message}</span><br/>
                                </c:forEach>
                            </c:if>
                        </c:when>

                        <c:otherwise>
                            <div style="color: red;">${warnMessage}</div>
                        </c:otherwise>
                    </c:choose>
                    <a href="${pageContext.request.contextPath}/api/V1/categories/add">
                        <button type="button">Создать категорию</button>
                    </a>
                </div>
                <br/>
                <div>
                    <label>Лимит:
                        <input type="number" name="limit" step="0.01" min="0.01" value="${budget.limit}" required/>
                    </label>
                    <c:if test="${not empty warns['limit']}">
                        <c:forEach var="message" items="${warns['limit']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <div>
                    <label>Период:
                        <input type="month" name="period" value="${budget.period}" required/>
                    </label>
                    <c:if test="${not empty warns['period']}">
                        <c:forEach var="message" items="${warns['period']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <button type="submit">Установить</button>
            </form>
            <br/>
            <br/>
            <form action="${pageContext.request.contextPath}/api/V1/budgets" method="get">
                <button type="submit">Отмена</button>
            </form>
        </div>
    </body>
</html>
