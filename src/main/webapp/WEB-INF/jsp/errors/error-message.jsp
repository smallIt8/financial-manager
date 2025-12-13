<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="ru,en">
<head>
    <title>Ошибка</title>
</head>
    <body>
        <div>
            <h2 style="color: red;">${errorMessage}</h2>
            <a href="${pageContext.request.contextPath}/api/V1/main-person">Вернуться в главное меню</a>
        </div>
    </body>
</html>
