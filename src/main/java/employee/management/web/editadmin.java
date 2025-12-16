package employee.management.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.AdminDAO;
import employee.management.model.Admin;

/**
 * Servlet implementation class editadmin
 */
@WebServlet("/editadmin")
public class editadmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AdminDAO adminDAO; 
    public editadmin() {
    	adminDAO = new AdminDAO();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  int id = Integer.parseInt(request.getParameter("id"));
		    
		    // Fetch the existing employee details from the database
		    Admin existingAdmin = adminDAO.selectAdmin(id);
		 // Forward the request to the edit-employee.jsp page
		    RequestDispatcher dispatcher = request.getRequestDispatcher("add-admin.jsp");
		    // Set the employee object as an attribute in the request
		    request.setAttribute("admin", existingAdmin);
		    dispatcher.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
