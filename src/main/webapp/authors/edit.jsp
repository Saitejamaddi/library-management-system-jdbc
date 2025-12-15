<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Author</title>
</head>
<body>

<h2>Edit Author</h2>

<form action="<%=request.getContextPath()%>/authors" method="post">

    <input type="hidden" name="id" value="${author.id}" />

    Full Name:
    <input type="text" name="fullName" value="${author.fullName}" required />
    <br><br>

    Country:
    <input type="text" name="country" value="${author.country}" required />
    <br><br>

    Date of Birth:
    <input type="text" name="dateOfBirth" value="${author.dateOfBirth}" required />
    <br><br>

    <input type="submit" value="Update Author" />

</form>

</body>
</html>
