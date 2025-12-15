package servlet;

import dao.AuthorBookDAO;
import dao.AuthorDAO;
import model.Author;
import model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/author-books")
public class AuthorBooksServlet extends HttpServlet {

    private AuthorBookDAO authorBookDAO = new AuthorBookDAO();
    private AuthorDAO authorDAO = new AuthorDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("authorId");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/authors");
            return;
        }

        int authorId = Integer.parseInt(idParam);

        Author author = authorDAO.getAuthorById(authorId);
        List<Book> books = authorBookDAO.getBooksByAuthor(authorId);

        request.setAttribute("author", author);
        request.setAttribute("books", books);

        request.getRequestDispatcher("/authors/books.jsp").forward(request, response);
    }
}
