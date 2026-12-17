<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Lgoin</title>
</head>
<body>
<h1>Login</h1>
<jsp:include page="/menu.html" />

<form method="post" action="login">

    <label>Login :</label>
    <input type="text" id="login" name="login" required><br><br>
    <label>Mot de passe :</label>
    <input type="password" id="mdp" name="mdp" required><br><br>

    <input type="submit" value="Se connecter">
</form>
<p>${requestScope.message}</p>
</body>
</html>
