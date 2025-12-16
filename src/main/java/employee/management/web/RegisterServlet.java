package employee.management.web;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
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
	            String sql = "INSERT INTO logintable (email, password, role) VALUES (?, ?, ?)";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setString(1, email);
	            stmt.setString(2, password); // Note: In production, hash passwords
	            stmt.setString(3, role);
	            int rows = stmt.executeUpdate();

	            if (rows > 0) {
	                response.sendRedirect("index.jsp?success=registered");
	            } else {
	                response.sendRedirect("register.jsp?error=failed");
	            }

	            conn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.sendRedirect("register.jsp?error=error");
	        }
	    }
	}