<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Add Author</title>
</head>
<body>

<h2>Add Author</h2>

<form action="<%=request.getContextPath()%>/authors" method="post">

    Full Name:
    <input type="text" name="fullName" required />
    <br><br>

    Country:
    <input type="text" name="country" required />
    <br><br>

    Date of Birth:
    <input type="text" name="dateOfBirth" required />
    <br><br>

    <input type="submit" value="Add Author" />

</form>

</body>
</html>
