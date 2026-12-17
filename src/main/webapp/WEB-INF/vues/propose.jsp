
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Proposer un nouveau article</title>
</head>
<body>
<h1>Proposer un nouvel article</h1>

<jsp:include page="/menu.html" />

<form method="post" action="propose">
    <label>Description :</label>
    <input type="text" id="desc" name="desc" required><br><br>
    <label>Prix minimal :</label>
    <input id="prix" name="prix" required></input><br><br>

    <input type="submit" value="Proposer">
</form>
<p>${requestScope.message}</p>
</body>
</html>
