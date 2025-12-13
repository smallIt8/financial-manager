<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Создание семейной группы</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Создание новой семейной группы:</h1>
            <form action="${pageContext.request.contextPath}/api/V1/families/add" method="post">
                <input type="hidden" name="creatorDto.personId" value="${currentPersonDto.personId}"/>
                <div>
                    <label>Имя семейной группы:
                        <input type="text" name="familyName" value="${family.familyName}" required/>
                    </label>
                    <c:if test="${not empty warns['familyName']}">
                        <c:forEach var="message" items="${warns['familyName']}">
                            <span style="color: red;">${message}</span><br/>
                        </c:forEach>
                    </c:if>
                </div>
                <br/>
                <button type="submit">Создать</button>
            </form>
            <br/>
            <br/>
            <form action="${pageContext.request.contextPath}/api/V1/families" method="get">
                <button type="submit">Отмена</button>
            </form>
        </div>
    </body>
</html>
