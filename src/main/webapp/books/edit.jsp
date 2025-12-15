<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Book</title>
</head>
<body>

<h2>Edit Book</h2>

<form action="<%=request.getContextPath()%>/books" method="post">

    <input type="hidden" name="id" value="${book.id}" />

    ISBN:
    <input type="text" name="isbn" value="${book.isbn}" required />
    <br><br>

    Publication Year:
    <input type="text" name="publicationYear" value="${book.publicationYear}" required />
    <br><br>

    Genre:
    <input type="text" name="genre" value="${book.genre}" required />
    <br><br>

    <input type="submit" value="Update Book" />

</form>

</body>
</html>
