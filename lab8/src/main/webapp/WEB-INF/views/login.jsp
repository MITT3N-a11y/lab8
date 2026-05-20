<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Вход</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center; margin-top: 100px; }
        .form-box { border: 1px solid #ccc; padding: 30px; border-radius: 8px; width: 300px; }
        input[type=text], input[type=password] { width: 100%; padding: 8px; margin: 8px 0; box-sizing: border-box; }
        input[type=submit] { width: 100%; padding: 10px; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .error { color: red; }
    </style>
</head>
<body>
<div class="form-box">
    <h2>Вход в систему</h2>
    <p class="error">${errorMessage}</p>
    <form action="LoginServlet" method="POST">
        <p>Логин: <input name="name" type="text"/></p>
        <p>Пароль: <input name="password" type="password"/></p>
        <input type="submit" value="Войти"/>
    </form>
    <p><small>Логин: admin / Пароль: admin</small></p>
</div>
</body>
</html>