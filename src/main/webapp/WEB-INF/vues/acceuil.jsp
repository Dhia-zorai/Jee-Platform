<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Acceuil</title>
</head>
<body>
<h1>Acceuil</h1>
<jsp:include page="/menu.html" />
<p>Bonjour, ${sessionScope.user.login} !</p>
<p>${requestScope.message}</p>
</body>
</html>
