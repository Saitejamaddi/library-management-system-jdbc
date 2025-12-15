<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Borrow Records</title>
</head>
<body>

	<h2>Borrow Records</h2>
	<a href="<%=request.getContextPath()%>/borrow/new"> Borrow New Book
	</a>

	<br>
	<br>


	<table border="1">
		<tr>
			<th>ID</th>
			<th>Borrower</th>
			<th>Book</th>
			<th>Status</th>
			<th>Action</th>
		</tr>

		<%
		java.sql.ResultSet rs = (java.sql.ResultSet) request.getAttribute("records");
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt("id")%></td>
			<td><%=rs.getString("borrower")%></td>
			<td><%=rs.getString("book")%></td>
			<td><%=rs.getString("status")%></td>
			<td>
				<%
				if ("BORROWED".equals(rs.getString("status"))) {
				%> <a
				href="<%=request.getContextPath()%>/borrow?action=return&id=<%=rs.getInt("id")%>">
					Return </a> <%
 }
 %>
			</td>
		</tr>
		<%
		}
		%>

	</table>

</body>
</html>
