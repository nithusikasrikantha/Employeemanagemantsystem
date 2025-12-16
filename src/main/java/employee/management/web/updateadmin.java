package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.AdminDAO;
import employee.management.model.Admin;


@WebServlet("/updateadmin")
public class updateadmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AdminDAO adminDAO; 
   
    public updateadmin() {
    	adminDAO = new AdminDAO();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Get the employee ID and other details from the form
	    int id = Integer.parseInt(request.getParameter("id"));
	    String name = request.getParameter("name");
	    String email = request.getParameter("email");
	    String phone = request.getParameter("phone");
	    double salary = Double.parseDouble(request.getParameter("salary"));
	    String department = request.getParameter("department");
	    String designation = request.getParameter("designation");
	    java.sql.Date joiningDate = java.sql.Date.valueOf(request.getParameter("joiningDate"));

	    // Create an Employee object with the provided data
	    Admin book = new Admin(id, name, email, phone, salary, department, designation,joiningDate);

	    // Update the employee details in the database
	    try {
			adminDAO.updateAdmin(book);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    // Redirect to the employee list page
	    response.sendRedirect("adminlist");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
