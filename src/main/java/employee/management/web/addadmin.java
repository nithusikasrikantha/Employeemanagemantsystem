package employee.management.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.AdminDAO;


@WebServlet("/addadmin")
public class addadmin extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AdminDAO adminDAO;
    public addadmin() {
    	adminDAO = new AdminDAO();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   
		    // Forward the request to the new-employee.jsp form for input
		    RequestDispatcher dispatcher = request.getRequestDispatcher("add-admin.jsp");
		    dispatcher.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
