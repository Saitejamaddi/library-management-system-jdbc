<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Authors</title>
</head>
<body>

	<h2>Authors</h2>

	<a href="<%=request.getContextPath()%>/authors/add.jsp">Add Author</a>

	<br>
	<br>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Full Name</th>
			<th>Country</th>
			<th>Date of Birth</th>
			<th>Action</th>
		</tr>


		<c:forEach var="a" items="${authors}">
			<tr>
				<td>${a.id}</td>
				<td>${a.fullName}</td>
				<td>${a.country}</td>
				<td>${a.dateOfBirth}</td>
				<td><a
					href="<%=request.getContextPath()%>/authors?action=edit&id=${a.id}">
						Edit </a> | <a
					href="<%=request.getContextPath()%>/authors?action=delete&id=${a.id}">
						Delete </a> | <a
					href="<%=request.getContextPath()%>/author-books?authorId=${a.id}">
						View Books </a></td>

			</tr>
		</c:forEach>

	</table>

</body>
</html>
