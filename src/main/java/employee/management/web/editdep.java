package employee.management.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.DepartmentDAO;
import employee.management.model.Department;

/**
 * Servlet implementation class editdep
 */
@WebServlet("/editdep")
public class editdep extends HttpServlet {
	
		private static final long serialVersionUID = 1L;
		private DepartmentDAO departmentDAO;  
	    
	    public editdep() {
	    	departmentDAO = new DepartmentDAO();
	    }

		
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			int id = Integer.parseInt(request.getParameter("id"));
			Department existingDepartment = departmentDAO.selectDepartment(id);
			RequestDispatcher dispatcher = request.getRequestDispatcher("add-department.jsp");
			request.setAttribute("department", existingDepartment);
			dispatcher.forward(request, response);

		}

		
		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
			doGet(request, response);
		}

	}
