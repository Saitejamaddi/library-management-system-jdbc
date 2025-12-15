<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Library Management System</title>
</head>
<body>

	<h1>📚 Library Management System</h1>

	<hr>

	<h2>Master Data</h2>
	<ul>
		<li><a href="<%=request.getContextPath()%>/books">Books</a></li>
		<li><a href="<%=request.getContextPath()%>/authors">Authors</a></li>
		<li><a href="<%=request.getContextPath()%>/borrowers">Borrowers</a></li>
	</ul>

	<hr>

	<h2>Transactions</h2>
	<ul>
		<li><a href="<%=request.getContextPath()%>/borrow">Borrow
				Records</a></li>
		<li><a href="<%=request.getContextPath()%>/borrow/new">Borrow
				New Book</a></li>
	</ul>

	<hr>

	<h2>Relationships</h2>
	<ul>
		<li><em>Books by Author</em><br> (Open Authors → View Books)
		</li>
		<li><em>Authors of a Book</em><br> (Open Books → View
			Authors)</li>
	</ul>

	<hr>

	<h2>History</h2>
	<ul>
		<li><em>Borrow History</em><br> (Open Borrowers → View
			History)</li>
	</ul>

	<hr>

	<p>
		<i>Simple • Clean • JDBC + Servlets + JSP</i>
	</p>

</body>
</html>
