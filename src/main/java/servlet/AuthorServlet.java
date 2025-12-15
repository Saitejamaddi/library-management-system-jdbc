package servlet;

import dao.AuthorDAO;
import model.Author;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/authors")
public class AuthorServlet extends HttpServlet {

	private AuthorDAO authorDAO = new AuthorDAO();
	private dao.AuthorBookDAO authorBookDAO = new dao.AuthorBookDAO();


	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("delete".equals(action)) {
		    int id = Integer.parseInt(request.getParameter("id"));

		    authorBookDAO.deleteMappingsByAuthorId(id);
		    authorDAO.deleteAuthor(id);

		    response.sendRedirect(request.getContextPath() + "/authors");
		    return;
		}


		if ("edit".equals(action)) {
			int id = Integer.parseInt(request.getParameter("id"));
			Author author = authorDAO.getAuthorById(id);
			request.setAttribute("author", author);
			request.getRequestDispatcher("/authors/edit.jsp").forward(request, response);
			return;
		}

		List<Author> authors = authorDAO.getAllAuthors();
		request.setAttribute("authors", authors);
		request.getRequestDispatcher("/authors/list.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String idParam = request.getParameter("id");

	    String fullName = request.getParameter("fullName");
	    String country = request.getParameter("country");
	    String dateOfBirth = request.getParameter("dateOfBirth");

	    if (idParam == null || idParam.isEmpty()) {
	        authorDAO.addAuthor(fullName, country, dateOfBirth);
	    } else {
	        int id = Integer.parseInt(idParam);
	        authorDAO.updateAuthor(id, fullName, country, dateOfBirth);
	    }

	    response.sendRedirect(request.getContextPath() + "/authors");
	}

}
