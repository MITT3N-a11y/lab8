<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Факультет</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; margin-top: 10px; }
        th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }
        th { background: #2196F3; color: white; }
        nav a { margin-right: 15px; text-decoration: none; color: #4CAF50; font-weight: bold; }
        .error { color: red; }
        .success { color: green; }
        input[type=text] { padding: 6px; margin: 4px 0; }
        input[type=submit] { padding: 8px 16px; background: #2196F3; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .checkbox-list { display: flex; flex-wrap: wrap; gap: 8px; margin: 8px 0; }
        .checkbox-list label { background: #f0f0f0; padding: 4px 10px; border-radius: 4px; cursor: pointer; }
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

<h2>Факультет: ${faculty.facultyName}</h2>

<h3>Группы факультета</h3>
<table>
    <tr>
        <th>Название группы</th>
        <th>Студенты</th>
    </tr>
    <c:forEach items="${faculty.groups}" var="group">
        <tr>
            <td>${group.groupName}</td>
            <td>
                <c:choose>
                    <c:when test="${empty group.students}">—</c:when>
                    <c:otherwise>
                        <c:forEach items="${group.students}" var="student">
                            <div>${student.name}</div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
</table>

<h3>Добавить группу на факультет</h3>
<p class="error">${errorMessage}</p>
<p class="success">${successMessage}</p>
<form method="POST" action="FacultyGroupServlet">
    <p>Название группы: <input name="groupName" type="text" placeholder="Например: ИВТ-102"/></p>
    <p>Добавить студентов:</p>
    <div class="checkbox-list">
        <c:forEach items="${allStudents}" var="student">
            <label>
                <input type="checkbox" name="students" value="${student.id}"/>
                ${student.name}
            </label>
        </c:forEach>
    </div>
    <input type="submit" value="Добавить группу"/>
</form>
</body>
</html>