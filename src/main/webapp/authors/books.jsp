<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Books by Author</title>
</head>
<body>

	<h2>Books by ${author.fullName}</h2>

	<a href="<%=request.getContextPath()%>/authors">← Back to Authors</a>

	<br>
	<br>

	<c:if test="${empty books}">
		<p>No books assigned to this author.</p>
	</c:if>

	<c:if test="${not empty books}">
		<table border="1">
			<tr>
				<th>ID</th>
				<th>ISBN</th>
				<th>Publication Year</th>
				<th>Genre</th>
			</tr>

			<c:forEach var="b" items="${books}">
				<tr>
					<td>${b.id}</td>
					<td>${b.isbn}</td>
					<td>${b.publicationYear}</td>
					<td>${b.genre}</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

</body>
</html>
