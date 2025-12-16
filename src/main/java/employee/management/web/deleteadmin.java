package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.AdminDAO;

/**
 * Servlet implementation class deleteadmin
 */
@WebServlet("/deleteadmin")
public class deleteadmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AdminDAO adminDAO; 
	
    public deleteadmin() {
    	adminDAO = new AdminDAO();
    }

protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	doGet(request, response);
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Get the employee ID from the request parameter
	    int id = Integer.parseInt(request.getParameter("id"));
	    
	    // Delete the employee from the database
	    try {
			adminDAO.deleteAdmin(id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    
	    // Redirect to the employee list page after deletion
	    response.sendRedirect("adminlist");}
	

	
	   
	}


