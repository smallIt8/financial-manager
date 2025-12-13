<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Добавление транзакции</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Добавление новой транзакции:</h1>
            <form action="${pageContext.request.contextPath}/api/V1/transactions/add" method="post">
                <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                <div>
                    <label>Имя транзакции:
                        <input type="text" name="name" value="${transaction.transactionName}" required/>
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
                            <option value="EXPENSE" >Расходная</option>
                            <option value="INCOME">Приходная</option>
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
                                <select name="categoryId" id="categorySelect" required>
                                    <c:forEach var="category" items="${categories}">
                                        <option value="${category.categoryId}">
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
                        <input type="number" name="amount" step="0.01" min="0.01" value="${transaction.amount}" required/>
                    </label>
                    <c:if test="${not empty warns['amount']}">
                        <c:forEach var="message" items="${warns['amount']}">
                            <span style="color:red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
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
                <button type="submit">Добавить</button>
            </form>
            <br/>
            <br/>
            <form action="${pageContext.request.contextPath}/api/V1/transactions" method="get">
                <button type="submit">Отмена</button>
            </form>
        </div>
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
                            option.value = category.categoryId;
                            option.textContent = category['categoryName'];
                            categorySelect.appendChild(option);
                        });
                    })
            });
        </script>
    </body>
</html>
