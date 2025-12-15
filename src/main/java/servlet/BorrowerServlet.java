package servlet;

import dao.BorrowerDAO;
import model.Borrower;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/borrowers")
public class BorrowerServlet extends HttpServlet {

    private BorrowerDAO borrowerDAO = new BorrowerDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Borrower> borrowers = borrowerDAO.getAllBorrowers();
        request.setAttribute("borrowers", borrowers);
        request.getRequestDispatcher("/borrowers/list.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");

        borrowerDAO.addBorrower(fullName, email, phoneNumber);

        response.sendRedirect(request.getContextPath() + "/borrowers");
    }
}
