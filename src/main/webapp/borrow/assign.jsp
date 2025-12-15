<%@ page contentType="text/html;charset=UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Borrow Book</title>
</head>
<body>

	<h2>Borrow Book</h2>
	<c:if test="${not empty error}">
		<p style="color: red; font-weight: bold;">${error}</p>
	</c:if>


	<form action="<%=request.getContextPath()%>/borrow" method="post">

		Borrower: <select name="borrowerId" required>
			<c:forEach var="b" items="${borrowers}">
				<option value="${b.id}"
					<c:if test="${b.id == selectedBorrowerId}">selected</c:if>>
					${b.fullName}</option>
			</c:forEach>
		</select> <br> <br> Book: <select name="bookId" required>
			<c:forEach var="bk" items="${books}">
				<option value="${bk.id}">${bk.isbn}</option>
			</c:forEach>
		</select> <br> <br> <input type="submit" value="Borrow Book" />

	</form>

</body>
</html>
