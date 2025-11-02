<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Обновление данных бюджета</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление данных бюджета пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty budgets}">
                        <h3>Выберите бюджет для обновления:</h3>
                        <c:forEach var="budget" items="${budgets}">
                            <div class="budget-box">
                                <p>${budget.budgetName} | ${budget.categoryDto.categoryName} | ${budget.limit} | ${budget.period}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/budgets/update/${budget.budgetId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Обновить</button>
                                </form>
                            </div>
                        </c:forEach>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/budgets" method="get">
                            <input type="hidden" name="action" value="back"/>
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
                        <h3>Обновление бюджета: <span style="color: orange;">${budget.budgetName}</span></h3>
                        <form action="${pageContext.request.contextPath}/api/V1/budgets/update" method="post">
                            <input type="hidden" name="budgetId" value="${budget.budgetId}"
                            <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                            <div>
                                <label>Имя бюджета:
                                    <input type="text" name="name" value="${budget.budgetName}" required/>
                                </label>
                                <c:if test="${not empty warns['budgetName']}">
                                    <c:forEach var="message" items="${warns['budgetName']}">
                                        <span style="color: red;">${message}</span><br/>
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
                                </c:choose>
                                <a href="${pageContext.request.contextPath}/api/V1/categories/add">
                                    <button type="button">Создать категорию</button>
                                </a>
                            </div>
                            <br/>
                            <div>
                                <label>Лимит:
                                    <input type="number" name="limit" value="${budget.limit}" step="0.01" min="0.01" required/>
                                </label>
                                <c:if test="${not empty warns['limit']}">
                                    <c:forEach var="message" items="${warns['limit']}">
                                        <span style="color: red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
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
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/budgets/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
