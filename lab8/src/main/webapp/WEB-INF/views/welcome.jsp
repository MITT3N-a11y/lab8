<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Список группы</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }
        th { background: #4CAF50; color: white; }
        nav a { margin-right: 15px; text-decoration: none; color: #4CAF50; font-weight: bold; }
        .error { color: red; }
        input[type=text] { padding: 6px; margin: 4px 0; }
        input[type=submit] { padding: 8px 16px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; }
    </style>
</head>
<body>
<nav>
    <a href="GroupListServlet">👥 Студенты</a>
    <a href="FacultyGroupServlet">🏫 Факультет</a>
    <a href="LabServlet">🔬 Лабораторные</a>
    <a href="LoginServlet">🚪 Выйти</a>
</nav>
<hr/>

<h2>Добро пожаловать, ${name}!</h2>

<h3>Список студентов группы</h3>
<table>
    <tr>
        <th>Имя</th>
        <th>Телефон</th>
        <th>Email</th>
        <th>Лабораторные</th>
    </tr>
    <c:forEach items="${group}" var="person">
        <tr>
            <td>${person.name}</td>
            <td>${person.phone}</td>
            <td>${person.email}</td>
            <td>
                <c:choose>
                    <c:when test="${empty person.labs}">—</c:when>
                    <c:otherwise>
                        <c:forEach items="${person.labs}" var="lab">
                            <div>${lab}</div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
</table>

<h3>Добавить студента</h3>
<p class="error">${errorMessage}</p>
<form method="POST" action="GroupListServlet">
    <p>Имя: <input name="nname" type="text"/></p>
    <p>Телефон: <input name="nphone" type="text"/></p>
    <p>Email: <input name="nemail" type="text"/></p>
    <input type="submit" value="Добавить"/>
</form>
</body>
</html>