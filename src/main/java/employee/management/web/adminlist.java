package employee.management.web;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.AdminDAO;
import employee.management.model.Admin;

/**
 * Servlet implementation class adminlist
 */
@WebServlet("/adminlist")
public class adminlist extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AdminDAO adminDAO;  
    
    public adminlist() {
    	adminDAO = new AdminDAO(); 
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Fetch all employees from the database
	    List<Admin> listAdmin = adminDAO.selectAllAdmins();
	    
	    // Set the list as an attribute in the request
	    request.setAttribute("listAdmin", listAdmin);
	    
	    // Forward the request to the JSP page for displaying the employees
	    RequestDispatcher dispatcher = request.getRequestDispatcher("admin-list.jsp");
	    dispatcher.forward(request, response);
	}
 
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
