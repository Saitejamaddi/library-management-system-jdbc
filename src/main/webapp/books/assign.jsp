<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Assign Author to Book</title>
</head>
<body>

<h2>Assign Author to Book</h2>

<form action="<%=request.getContextPath()%>/author-book" method="post">

    Book:
    <select name="bookId" required>
        <c:forEach var="b" items="${books}">
            <option value="${b.id}">
                ${b.isbn} - ${b.genre}
            </option>
        </c:forEach>
    </select>

    <br><br>

    Author:
    <select name="authorId" required>
        <c:forEach var="a" items="${authors}">
            <option value="${a.id}">
                ${a.fullName}
            </option>
        </c:forEach>
    </select>

    <br><br>

    <input type="submit" value="Assign Author" />

</form>

</body>
</html>
