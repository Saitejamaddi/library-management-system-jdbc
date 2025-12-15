<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Borrow History</title>
</head>
<body>

	<h2>Borrow History</h2>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Book ISBN</th>
			<th>Status</th>
			<th>Borrowed At</th>
			<th>Last Updated</th>
		</tr>

		<%
		java.sql.ResultSet rs = (java.sql.ResultSet) request.getAttribute("history");
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt("id")%></td>
			<td><%=rs.getString("isbn")%></td>
			<td><%=rs.getString("status")%></td>
			<td><%=rs.getTimestamp("created_at")%></td>
			<td><%=rs.getTimestamp("updated_at")%></td>
		</tr>
		<%
		}
		%>

	</table>

	<br>
	<a href="<%=request.getContextPath()%>/borrowers">Back to Borrowers</a>

</body>
</html>
