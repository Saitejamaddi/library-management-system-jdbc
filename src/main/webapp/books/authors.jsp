<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Authors of Book</title>
</head>
<body>

	<h2>Authors of Book (ISBN: ${book.isbn})</h2>

	<a href="<%=request.getContextPath()%>/books">← Back to Books</a>

	<br>
	<br>

	<c:if test="${empty authors}">
		<p>No authors assigned to this book.</p>
	</c:if>

	<c:if test="${not empty authors}">
		<table border="1">
			<tr>
				<th>ID</th>
				<th>Full Name</th>
				<th>Country</th>
				<th>Date of Birth</th>
			</tr>

			<c:forEach var="a" items="${authors}">
				<tr>
					<td>${a.id}</td>
					<td>${a.fullName}</td>
					<td>${a.country}</td>
					<td>${a.dateOfBirth}</td>
				</tr>
			</c:forEach>
		</table>
	</c:if>

</body>
</html>
