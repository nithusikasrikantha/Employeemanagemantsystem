package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.DepartmentDAO;
import employee.management.model.Department;


@WebServlet("/insertdep")
public class insertdep extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private DepartmentDAO departmentDAO;   
   
    public insertdep() {
    	departmentDAO = new DepartmentDAO();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String location = request.getParameter("location");
		String dephead = request.getParameter("dephead");
		Department newDepartment = new Department(name,location, dephead);
		try {
			departmentDAO.insertDepartment(newDepartment);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		response.sendRedirect("deplist");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
