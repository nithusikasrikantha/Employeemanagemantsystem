package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import employee.management.dao.LeaveDAO;
import employee.management.model.Leave;

/**
 * Servlet implementation class ApplyLeaveServlet
 */
@WebServlet("/ApplyLeaveServlet")
public class ApplyLeaveServlet extends HttpServlet {
	 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        HttpSession session = request.getSession();
	        String employeeEmail = (String) session.getAttribute("email");
	        if (employeeEmail == null) {
	            response.sendRedirect("Login.jsp");
	            return;
	        }

	        String leaveType = request.getParameter("leaveType");
	        String fromDate = request.getParameter("fromDate");
	        String toDate = request.getParameter("toDate");
	        String reason = request.getParameter("reason");

	        Leave leave = new Leave(0, employeeEmail, leaveType, fromDate, toDate, reason, "PENDING");
	        LeaveDAO leaveDAO = new LeaveDAO();
	        try {
	            leaveDAO.addLeave(leave);
	            // Optionally set a success message or fetch recent leave
	            request.setAttribute("success", "Leave application submitted successfully!");
	            request.getRequestDispatcher("viewLeave.jsp").forward(request, response); // Forward instead of redirect to pass data
	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Database error: " + e.getMessage());
	            request.getRequestDispatcher("error.jsp").forward(request, response);
	        }
	    }
	}