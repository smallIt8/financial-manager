<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Выбор семейной группы для обновления</title>
    </head>
    <body>
        <div style="text-align: left;">
            <h1 style="text-align: center;">Обновление семейной группы пользователя:
                <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
            <div>
                <c:choose>
                    <c:when test="${not empty families}">
                        <h3>Выберите семейную группу для обновления:</h3>
                        <c:forEach var="family" items="${families}">
                            <div class="family-box">
                                <p>${family.familyName}</p>
                                <form action="${pageContext.request.contextPath}/api/V1/families/update/${family.familyId}"
                                      method="get" style="display:inline;">
                                    <button type="submit">Обновить</button>
                                </form>
                            </div>
                        </c:forEach>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/families" method="get">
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
                        <h3>Обновление семейной группы: <span style="color: orange;">${family.familyName}</span></h3>
                        <form action ="${pageContext.request.contextPath}/api/V1/families/update" method="post">
                            <input type="hidden" name="familyId" value="${family.familyId}"/>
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
                            <button type="submit">Сохранить изменения</button>
                        </form>
                        <br/>
                        <br/>
                        <form action="${pageContext.request.contextPath}/api/V1/families/update" method="get">
                            <button type="submit">Отмена</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>
