package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.LeaveDAO;
import employee.management.model.Leave;

@SuppressWarnings("serial")
@WebServlet("/UpdateLeaveServlet")
public class UpdateLeaveServlet extends HttpServlet {
	  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        int id = Integer.parseInt(request.getParameter("id"));
	        String leaveType = request.getParameter("leaveType");
	        String fromDate = request.getParameter("fromDate");
	        String toDate = request.getParameter("toDate");
	        String reason = request.getParameter("reason");
	        String status = request.getParameter("status");

	        Leave leave = new Leave(id, "", leaveType, fromDate, toDate, reason, status);
	        LeaveDAO leaveDAO = new LeaveDAO();
	        try {
	            leaveDAO.updateLeave(leave);
	            response.sendRedirect("manageLeave.jsp");
	        } catch (SQLException e) {
	            e.printStackTrace();
	            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error");
	        }
	    }
	}