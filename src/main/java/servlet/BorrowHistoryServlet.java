package servlet;

import dao.BorrowRecordDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/borrow-history")
public class BorrowHistoryServlet extends HttpServlet {

    private BorrowRecordDAO borrowRecordDAO = new BorrowRecordDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int borrowerId = Integer.parseInt(request.getParameter("borrowerId"));

        request.setAttribute(
                "history",
                borrowRecordDAO.getBorrowHistoryByBorrower(borrowerId)
        );

        request.getRequestDispatcher("/borrow/history.jsp")
               .forward(request, response);
    }
}
