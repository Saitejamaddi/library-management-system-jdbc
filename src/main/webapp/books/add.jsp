<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
</head>
<body>

<h2>Add New Book</h2>

<form action="<%=request.getContextPath()%>/books" method="post">

    ISBN:
    <input type="text" name="isbn" required />
    <br><br>

    Publication Year:
    <input type="text" name="publicationYear" required />
    <br><br>

    Genre:
    <input type="text" name="genre" required />
    <br><br>

    <input type="submit" value="Add Book" />

</form>

</body>
</html>
