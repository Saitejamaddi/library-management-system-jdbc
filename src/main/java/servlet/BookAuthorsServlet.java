package servlet;

import dao.AuthorBookDAO;
import dao.BookDAO;
import model.Author;
import model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/book-authors")
public class BookAuthorsServlet extends HttpServlet {

    private AuthorBookDAO authorBookDAO = new AuthorBookDAO();
    private BookDAO bookDAO = new BookDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("bookId");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }

        int bookId = Integer.parseInt(idParam);

        Book book = bookDAO.getBookById(bookId);
        List<Author> authors = authorBookDAO.getAuthorsByBook(bookId);

        request.setAttribute("book", book);
        request.setAttribute("authors", authors);

        request.getRequestDispatcher("/books/authors.jsp").forward(request, response);
    }
}
