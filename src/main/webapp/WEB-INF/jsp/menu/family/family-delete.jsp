<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
    <head>
        <title>Удаление семейной группы</title>
        <style>
            .warningMessage {
                color: red;
                font-weight: bold;
            }
        </style>
    </head>
    <body>
       <div style="text-align: left;">
           <div>
               <c:choose>
                   <c:when test="${not empty families}">
                       <h1 style="text-align: center;">Удаление данных семейной группы пользователя:
                           <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
                       <h3>Выберите семейную группу для удаления:</h3>
                       <c:forEach var="family" items="${families}">
                           <div class="family-box">
                               <p>${family.familyName}</p>
                               <form action="${pageContext.request.contextPath}/api/V1/families/delete/${family.familyId}"
                                     method="get" style="display:inline;">
                                   <button type="submit">Удалить</button>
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
                       <div style="text-align: center;">
                           <h1>Удаление семейной группы: <span style="color: orange;">${family.familyName}</span>
                               пользователя: <span style="color: blue;">${currentPersonDto.fullName}</span></h1>
                           <c:if test="${not empty warningMessage}">
                               <p class="warningMessage">${warningMessage}</p>
                           </c:if>
                           <form action="${pageContext.request.contextPath}/api/V1/families/delete" method="post">
                               <input type="hidden" name="familyId" value="${family.familyId}"/>
                               <button type="submit" style="background-color: red; color: white;">Удалить</button>
                           </form>
                           <form action="${pageContext.request.contextPath}/api/V1/families/delete" method="get">
                               <button type="submit">Отмена</button>
                           </form>
                       </div>
                   </c:otherwise>
               </c:choose>
           </div>
       </div>
    </body>
</html>
