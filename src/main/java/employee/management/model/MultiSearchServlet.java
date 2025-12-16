package employee.management.model;

import java.io.IOException;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import employee.management.dao.*;
import employee.management.model.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/MultiSearchServlet")
public class MultiSearchServlet extends HttpServlet {
	@Override
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        String keyword = request.getParameter("keyword");

	        List<Employee> employeeList = new ArrayList<>();
	        List<Admin> adminList = new ArrayList<>();
	        List<Department> departmentList = new ArrayList<>();
	        List<Project> projectList = new ArrayList<>();

	        try {
	            Class.forName("com.mysql.jdbc.Driver");
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/management", "root", "bhavana@");

	            // Search Employees
	            PreparedStatement empStmt = con.prepareStatement("SELECT * FROM employees WHERE name LIKE ?");
	            empStmt.setString(1, "%" + keyword + "%");
	            ResultSet empRs = empStmt.executeQuery();
	            while (empRs.next()) {
	                Employee emp = new Employee();
	                emp.setId(empRs.getInt("id"));
	                emp.setName(empRs.getString("name"));
	                emp.setDepartment(empRs.getString("department"));
	                emp.setDesignation(empRs.getString("designation"));
	                emp.setJoiningDate(empRs.getDate("joiningDate"));
	                employeeList.add(emp);
	            }

	            // Search Admins
	            PreparedStatement admStmt = con.prepareStatement("SELECT * FROM admins WHERE name LIKE ?");
	            admStmt.setString(1, "%" + keyword + "%");
	            ResultSet admRs = admStmt.executeQuery();
	            while (admRs.next()) {
	                Admin admin = new Admin();
	                admin.setId(admRs.getInt("id"));
	                admin.setName(admRs.getString("name"));
	                admin.setDepartment(admRs.getString("department"));
	                admin.setDesignation(admRs.getString("designation"));
	                adminList.add(admin);
	            }

	            // Search Departments
	            PreparedStatement depStmt = con.prepareStatement("SELECT * FROM departments WHERE name LIKE ?");
	            depStmt.setString(1, "%" + keyword + "%");
	            ResultSet depRs = depStmt.executeQuery();
	            while (depRs.next()) {
	                Department dept = new Department();
	                dept.setId(depRs.getInt("id"));
	                dept.setName(depRs.getString("name"));
	                dept.setLocation(depRs.getString("location"));
	                dept.setDephead(depRs.getString("dephead"));
	                departmentList.add(dept);
	            }

	            // Search Projects
	            PreparedStatement projectStmt = con.prepareStatement("SELECT * FROM projects WHERE name LIKE ?");
	            projectStmt.setString(1, "%" + keyword + "%");
	            ResultSet projectRs = projectStmt.executeQuery();
	            while (projectRs.next()) {
	                Project project = new Project(0, keyword, keyword, keyword,keyword);
	                project.setId(projectRs.getInt("id"));
	                project.setName(projectRs.getString("name"));
	                project.setHead(projectRs.getString("head"));
	                project.setDepartment(projectRs.getString("department"));
	                project.setDuration(projectRs.getString("duration"));
	                projectList.add(project);
	            }

	            request.setAttribute("employeeList", employeeList);
	            request.setAttribute("adminList", adminList);
	            request.setAttribute("departmentList", departmentList);
	            request.setAttribute("projectList", projectList);

	            request.getRequestDispatcher("searchResults.jsp").forward(request, response);

	        } catch (Exception e) {
	            throw new ServletException(" error", e);
	        }
	    }
	}