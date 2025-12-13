<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Обновление данных транзакции</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление данных транзакции пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty transactions}">
                        <h3>Выберите транзакцию для обновления:</h3>
                        <c:forEach var="transaction" items="${transactions}">
                            <div class="transaction-box">
                                <p>${transaction.transactionName} |
                                        ${transaction.type.typeName} |
                                        ${transaction.categoryDto.categoryName} |
                                        ${transaction.amount} |
                                        ${transaction.transactionDate}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/transactions/update/${transaction.transactionId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Обновить</button>
                                </form>
                            </div>
                        </c:forEach>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/transactions" method="get">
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
                        <h3>Обновление транзакции: <span style="color: orange;">${transaction.transactionName}</span></h3>
                        <form action="${pageContext.request.contextPath}/api/V1/transactions/update" method="post">
                            <input type="hidden" name="transactionId" value="${transaction.transactionId}"/>
                            <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                            <div>
                                <label>Имя транзакции:
                                    <input type="text" name="transactionName" value="${transaction.transactionName}" required/>
                                </label>
                                <c:if test="${not empty warns['transactionName']}">
                                    <c:forEach var="message" items="${warns['transactionName']}">
                                        <span style="color:red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <div>
                                <label>Тип транзакции:
                                    <select name="type" id="transactionType">
                                        <option value="EXPENSE" <c:if test="${transaction.type == 'EXPENSE'}">selected</c:if>>Расходная</option>
                                        <option value="INCOME" <c:if test="${transaction.type == 'INCOME'}">selected</c:if>>Приходная</option>
                                    </select>
                                </label>
                                <c:if test="${not empty warns['type']}">
                                    <c:forEach var="message" items="${warns['type']}">
                                        <span style="color:red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <div>
                                <c:choose>
                                    <c:when test="${not empty categories}">
                                        <label>Категория:
                                            <select name="categoryDto.categoryId" id="categorySelect" required>
                                                <c:forEach var="category" items="${categories}">
                                                    <option value="${category.categoryId}"
                                                            <c:if test="${transaction.categoryDto.categoryId eq category.categoryId}">selected</c:if>>
                                                            ${category.categoryName}
                                                    </option>
                                                </c:forEach>
                                            </select>
                                        </label>
                                        <c:if test="${not empty warns['categoryDto']}">
                                            <c:forEach var="message" items="${warns['categoryDto']}">
                                                <span style="color:red;">${message}</span><br/>
                                            </c:forEach>
                                        </c:if>
                                    </c:when>
                                    <c:otherwise>
                                        <p style="color: red;">Нет категорий для выбранного типа</p>
                                    </c:otherwise>
                                </c:choose>
                                <a href="${pageContext.request.contextPath}/api/V1/categories/add">
                                    <button type="button">Создать категорию</button>
                                </a>
                            </div>
                            <br/>
                            <div>
                                <label>Стоимость:
                                    <input type="number" name="amount" value="${transaction.amount}" step="0.01" min="0.01" required/>
                                </label>
                                <c:if test="${not empty warns['amount']}">
                                    <c:forEach var="message" items="${warns['amount']}">
                                        <span style="color:red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <div>
                                <label>Дата транзакции:
                                    <input type="date" name="transactionDate" value="${transaction.transactionDate}" required/>
                                </label>
                                <c:if test="${not empty warns['transactionDate']}">
                                    <c:forEach var="message" items="${warns['transactionDate']}">
                                        <span style="color:red;">${message}</span><br/>
                                    </c:forEach>
                                </c:if>
                            </div>
                            <br/>
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/transactions/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                        <script>
                            document.getElementById("transactionType").addEventListener("change", function() {
                                const selectedType = this.value;
                                const contextPath = "${pageContext.request.contextPath}";
                                fetch(contextPath + "/api/V1/categories/type/" + selectedType)
                                    .then(response => {
                                        if (!response.ok) {
                                            throw new Error('Network response was not ok: ' + response.status);
                                        }
                                        return response.json();
                                    })
                                    .then(data => {
                                        const categorySelect = document.getElementById("categorySelect");
                                        categorySelect.innerHTML = '';
                                        data.forEach(category => {
                                            const option = document.createElement("option");
                                            option.value = category['categoryId'];
                                            option.textContent = category['categoryName'];
                                            categorySelect.appendChild(option);
                                        });
                                    })
                            });
                        </script>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
