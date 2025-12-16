package employee.management.web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import employee.management.dao.EmployeeDAO;
import employee.management.model.Employee;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/")
public class EmployeeServlet extends HttpServlet {
	
		private static final long serialVersionUID = 1L;
		private EmployeeDAO employeeDAO; 
		
		public void init() {
			employeeDAO = new EmployeeDAO();
		}

		protected void doPost(HttpServletRequest request, HttpServletResponse response) 
				throws ServletException, IOException {
			doGet(request, response);
		}
		
		protected void doGet(HttpServletRequest request, HttpServletResponse response)
				throws ServletException, IOException {
			String action = request.getServletPath(); 
			try {
				switch (action) {
				case "/newemployee":
					showNewForm(request, response);
					break;
				case "/insertemployee":
					insertEmployee(request, response);
					break;
				case "/deleteemployee":
					deleteEmployee(request, response);
					break;
				case "/editemployee":
					showEditForm(request, response);
					break;
				case "/updateemployee":
					updateEmployee(request, response);
					break;
				default:
					listEmployee(request, response);
					break;
				}
			} catch (SQLException ex) {
				throw new ServletException(ex);
			}
		}
		
		//List user
		private void listEmployee(HttpServletRequest request, HttpServletResponse response)
		        throws SQLException, IOException, ServletException {
		    // Fetch all employees from the database
		    List<Employee> listEmployee = employeeDAO.selectAllEmployees();
		    
		    // Set the list as an attribute in the request
		    request.setAttribute("listEmployee", listEmployee);
		    
		    // Forward the request to the JSP page for displaying the employees
		    RequestDispatcher dispatcher = request.getRequestDispatcher("employee-list.jsp");
		    dispatcher.forward(request, response);
		}
		
		//Add new employee
		private void showNewForm(HttpServletRequest request, HttpServletResponse response)
		        throws ServletException, IOException {
		    // Forward the request to the new-employee.jsp form for input
		    RequestDispatcher dispatcher = request.getRequestDispatcher("add-employee.jsp");
		    dispatcher.forward(request, response);
		}
		

		//Edit employee form
		private void showEditForm(HttpServletRequest request, HttpServletResponse response)
		        throws SQLException, ServletException, IOException {
		    int id = Integer.parseInt(request.getParameter("id"));
		    
		    // Fetch the existing employee details from the database
		    Employee existingEmployee = employeeDAO.selectEmployee(id);
		 // Forward the request to the edit-employee.jsp page
		    RequestDispatcher dispatcher = request.getRequestDispatcher("add-employee.jsp");
		    // Set the employee object as an attribute in the request
		    request.setAttribute("employee", existingEmployee);
		    dispatcher.forward(request, response);
		}

		//Insert new employee
		private void insertEmployee(HttpServletRequest request, HttpServletResponse response)
		        throws SQLException, IOException {
		    // Get employee details from the request
		    String name = request.getParameter("name");
		    String email = request.getParameter("email");
		    String phone = request.getParameter("phone");
		    double salary = Double.parseDouble(request.getParameter("salary"));
		    String department = request.getParameter("department");
		    String designation = request.getParameter("designation");
		    java.sql.Date joiningDate = java.sql.Date.valueOf(request.getParameter("joiningDate"));

		    // Create a new Employee object with the provided details
		    Employee newEmployee = new Employee(name, email, phone, salary, department, designation, joiningDate);

		    // Insert the new employee into the database
		    employeeDAO.insertEmployee(newEmployee);

		    // Redirect to the employee list page
		    response.sendRedirect("list");
		}

		
		//Update employee
		
		private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
		        throws SQLException, IOException {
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
		    Employee book = new Employee(id, name, email, phone, salary, department, designation,joiningDate);

		    // Update the employee details in the database
		    employeeDAO.updateEmployee(book);

		    // Redirect to the employee list page
		    response.sendRedirect("list");
		}

		//Delete employee
		private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
		        throws SQLException, IOException {
		    // Get the employee ID from the request parameter
		    int id = Integer.parseInt(request.getParameter("id"));
		    
		    // Delete the employee from the database
		    employeeDAO.deleteEmployee(id);
		    
		    // Redirect to the employee list page after deletion
		    response.sendRedirect("list");
		}
		
		

	}
		
