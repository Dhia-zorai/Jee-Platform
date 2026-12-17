<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Liste des articles dans la platforme</title>
</head>
<body>

<h1>Articles des autres utilisateurs</h1>

<jsp:include page="/menu.html" />

<c:choose>
    <c:when test="${empty requestScope.autresUtilisateurs}">
        <p>Aucun autre utilisateur disponible.</p>
    </c:when>
    <c:otherwise>
        <c:forEach var="u" items="${requestScope.autresUtilisateurs}">
            <h2>${u.login}</h2>
            <c:choose>
                <c:when test="${empty u.articles}">
                    <p>Aucun article</p>
                </c:when>
                <c:otherwise>
                    <ul>
                        <c:forEach var="art" items="${u.articles}">
                            <li>${art.desc} — Prix min : ${art.prix}</li>
                        </c:forEach>
                    </ul>
                </c:otherwise>
            </c:choose>
        </c:forEach>
    </c:otherwise>
</c:choose>
</body>
</html>
