package employee.management.web;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	 private static final String DB_URL = "jdbc:mysql://localhost:3306/management";
	    private static final String DB_USER = "root";
	    private static final String DB_PASSWORD = "bhavana@";

	    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException {
	        String email = request.getParameter("email");
	        String password = request.getParameter("password");
	        String role = request.getParameter("role");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
	            String sql = "SELECT * FROM logintable WHERE email = ? AND password = ? AND role = ?";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setString(1, email);
	            stmt.setString(2, password); // Note: In production, hash passwords
	            stmt.setString(3, role);
	            ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                HttpSession session = request.getSession();
	                session.setAttribute("email", email);
	                session.setAttribute("role", role);

	                if (role.equals("employee")) {
	                    response.sendRedirect("employeeDashboard.jsp");
	                } else if (role.equals("admin")) {
	                    response.sendRedirect("adminHome.jsp");
	                }
	            } else {
	                response.sendRedirect("index.jsp?error=invalid");
	            }

	            conn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.sendRedirect("index.jsp?error=error");
	        }
	    }
	}