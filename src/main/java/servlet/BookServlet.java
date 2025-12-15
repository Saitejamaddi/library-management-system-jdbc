package servlet;

import dao.BookDAO;
import model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/books")
public class BookServlet extends HttpServlet {

	private BookDAO bookDAO = new BookDAO();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("edit".equals(action)) {
			int id = Integer.parseInt(request.getParameter("id"));
			Book book = bookDAO.getBookById(id);
			request.setAttribute("book", book);
			request.getRequestDispatcher("/books/edit.jsp").forward(request, response);
			return;
		}

		if ("delete".equals(action)) {
			int id = Integer.parseInt(request.getParameter("id"));
			bookDAO.deleteBook(id);
			response.sendRedirect(request.getContextPath() + "/books");
			return;
		}

		List<Book> books = bookDAO.getAllBooks();
		request.setAttribute("books", books);
		request.getRequestDispatcher("/books/list.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String idParam = request.getParameter("id");

		String isbn = request.getParameter("isbn");
		String publicationYear = request.getParameter("publicationYear");
		String genre = request.getParameter("genre");

		if (idParam == null || idParam.isEmpty()) {
			bookDAO.addBook(isbn, publicationYear, genre);
		} else {
			int id = Integer.parseInt(idParam);
			bookDAO.updateBook(id, isbn, publicationYear, genre);
		}

		response.sendRedirect(request.getContextPath() + "/books");
	}

}
