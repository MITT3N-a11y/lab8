<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Лабораторные работы</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }
        th { background: #FF9800; color: white; }
        nav a { margin-right: 15px; text-decoration: none; color: #4CAF50; font-weight: bold; }
        .error { color: red; }
        .success { color: green; }
        select { padding: 6px; margin: 4px 0; width: 250px; }
        input[type=submit] { padding: 8px 16px; background: #FF9800; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .checkbox-list { display: flex; flex-direction: column; gap: 6px; margin: 8px 0; }
        .checkbox-list label { background: #f0f0f0; padding: 6px 12px; border-radius: 4px; cursor: pointer; }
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

<h2>Назначение лабораторных работ</h2>

<h3>Текущие назначения</h3>
<table>
    <tr>
        <th>Студент</th>
        <th>Назначенные лабораторные</th>
    </tr>
    <c:forEach items="${group}" var="person">
        <tr>
            <td>${person.name}</td>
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

<h3>Назначить лабораторные</h3>
<p class="error">${errorMessage}</p>
<p class="success">${successMessage}</p>
<form method="POST" action="LabServlet">
    <p>Выберите студента:
        <select name="studentName">
            <option value="">-- выберите --</option>
            <c:forEach items="${group}" var="person">
                <option value="${person.name}">${person.name}</option>
            </c:forEach>
        </select>
    </p>
    <p>Выберите лабораторные (можно несколько):</p>
    <div class="checkbox-list">
        <c:forEach items="${availableLabs}" var="lab">
            <label>
                <input type="checkbox" name="labs" value="${lab}"/>
                ${lab}
            </label>
        </c:forEach>
    </div>
    <input type="submit" value="Назначить"/>
</form>
</body>
</html>