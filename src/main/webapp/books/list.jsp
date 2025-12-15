<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Books List</title>
</head>
<body>

	<h2>Books</h2>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>ISBN</th>
			<th>Publication Year</th>
			<th>Genre</th>
			<th>Action</th>
		</tr>


		<c:forEach var="b" items="${books}">
			<tr>
				<td>${b.id}</td>
				<td>${b.isbn}</td>
				<td>${b.publicationYear}</td>
				<td>${b.genre}</td>
				<td><a
					href="<%=request.getContextPath()%>/books?action=edit&id=${b.id}">
						Edit </a> | <a
					href="<%=request.getContextPath()%>/books?action=delete&id=${b.id}">
						Delete </a> | <a
					href="<%=request.getContextPath()%>/book-authors?bookId=${b.id}">
						View Authors </a></td>



			</tr>
		</c:forEach>

	</table>

</body>
</html>
