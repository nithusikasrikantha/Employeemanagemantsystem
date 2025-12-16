package employee.management.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.LeaveDAO;

/**
 * Servlet implementation class addleave
 */
@WebServlet("/addleave")
public class addleave extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private LeaveDAO leaveDAO;
    public addleave() {
    	leaveDAO = new LeaveDAO();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 RequestDispatcher dispatcher = request.getRequestDispatcher("add-leave.jsp");
		    dispatcher.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
