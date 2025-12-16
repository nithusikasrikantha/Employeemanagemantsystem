package employee.management.web;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.DepartmentDAO;
import employee.management.model.Department;

/**
 * Servlet implementation class deplist
 */
@WebServlet("/deplist")
public class deplist extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private DepartmentDAO departmentDAO;  
   
    public deplist() {
    	departmentDAO = new DepartmentDAO();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Department> listDepartment = departmentDAO.selectAllDepartments();
		request.setAttribute("listDepartment", listDepartment);
		RequestDispatcher dispatcher = request.getRequestDispatcher("department-list.jsp");
		dispatcher.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
