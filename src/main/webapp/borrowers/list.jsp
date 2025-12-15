<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Borrowers</title>
</head>
<body>

	<h2>Borrowers</h2>

	<a href="<%=request.getContextPath()%>/borrowers/add.jsp">Add
		Borrower</a>

	<br>
	<br>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Full Name</th>
			<th>Email</th>
			<th>Phone</th>
			<th>Action</th>
		</tr>


		<c:forEach var="b" items="${borrowers}">
			<tr>
				<td>${b.id}</td>
				<td>${b.fullName}</td>
				<td>${b.email}</td>
				<td>${b.phoneNumber}</td>
				<td><a
					href="<%=request.getContextPath()%>/borrow-history?borrowerId=${b.id}">
						View History </a> | <a
					href="<%=request.getContextPath()%>/borrow?borrowerId=${b.id}">
						Borrow New Book </a></td>

			</tr>
		</c:forEach>
	</table>

</body>
</html>
