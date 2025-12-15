package servlet;

import dao.BookDAO;
import dao.BorrowRecordDAO;
import dao.BorrowerDAO;
import model.Book;
import model.Borrower;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet({ "/borrow", "/borrow/new" })

public class BorrowRecordServlet extends HttpServlet {

	private BorrowRecordDAO borrowRecordDAO = new BorrowRecordDAO();
	private BorrowerDAO borrowerDAO = new BorrowerDAO();
	private BookDAO bookDAO = new BookDAO();

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if ("return".equals(action)) {
			int id = Integer.parseInt(request.getParameter("id"));
			borrowRecordDAO.returnBook(id);
			response.sendRedirect(request.getContextPath() + "/borrow");
			return;
		}

		String path = request.getServletPath();

		if ("/borrow/new".equals(path)) {
			String borrowerIdParam = request.getParameter("borrowerId");

			if (borrowerIdParam != null && !borrowerIdParam.isEmpty()) {
				request.setAttribute("selectedBorrowerId", Integer.parseInt(borrowerIdParam));
			}

			request.setAttribute("borrowers", borrowerDAO.getAllBorrowers());
			request.setAttribute("books", bookDAO.getAllBooks());
			request.getRequestDispatcher("/borrow/assign.jsp").forward(request, response);
			return;
		}

		request.setAttribute("records", borrowRecordDAO.getAllBorrowRecords());
		request.getRequestDispatcher("/borrow/list.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int borrowerId = Integer.parseInt(request.getParameter("borrowerId"));
		int bookId = Integer.parseInt(request.getParameter("bookId"));

		if (borrowRecordDAO.isBookAlreadyBorrowed(bookId)) {
			request.setAttribute("error", "This book is already borrowed and not yet returned.");
			request.setAttribute("borrowers", borrowerDAO.getAllBorrowers());
			request.setAttribute("books", bookDAO.getAllBooks());

			String borrowerIdParam = request.getParameter("borrowerId");
			if (borrowerIdParam != null) {
				request.setAttribute("selectedBorrowerId", Integer.parseInt(borrowerIdParam));
			}

			request.getRequestDispatcher("/borrow/assign.jsp").forward(request, response);
			return;
		}

		borrowRecordDAO.borrowBook(borrowerId, bookId);
		response.sendRedirect(request.getContextPath() + "/borrow");
	}

}
