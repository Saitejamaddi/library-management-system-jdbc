<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Add Borrower</title>
</head>
<body>

<h2>Add Borrower</h2>

<form action="<%=request.getContextPath()%>/borrowers" method="post">

    Full Name:
    <input type="text" name="fullName" required />
    <br><br>

    Email:
    <input type="email" name="email" required />
    <br><br>

    Phone Number:
    <input type="text" name="phoneNumber" required />
    <br><br>

    <input type="submit" value="Add Borrower" />

</form>

</body>
</html>
