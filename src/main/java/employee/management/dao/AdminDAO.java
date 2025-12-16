package employee.management.dao;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import employee.management.model.Admin;




public class AdminDAO {
	private String jdbcURL = "jdbc:mysql://localhost:3306/management?useUnicode=true&characterEncoding=UTF-8";
	private String jdbcUsername = "root";
	private String jdbcPassword = "bhavana@";

	
	private static final String INSERT_ADMINS_SQL = "INSERT INTO admins (name, email, phone, salary, department, designation, joiningDate) VALUES (?, ?, ?, ?, ?, ?, ?);";

	private static final String SELECT_ADMIN_BY_ID = "SELECT id, name, email, phone, salary, department, designation, joiningDate FROM admins WHERE id = ?;";
	private static final String SELECT_ALL_ADMINS = "SELECT * FROM admins;";
	private static final String DELETE_ADMINS_SQL = "DELETE FROM admins WHERE id = ?;";
	private static final String UPDATE_ADMINS_SQL = "UPDATE admins SET name = ?, email = ?, phone = ?, salary = ?, department = ?, designation = ?, joiningDate = ? WHERE id = ?;";

	public AdminDAO() {  
	}

	protected Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
		} catch (SQLException e) {
			
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		return connection;
	}
	
	//Insert  into admin
	public void insertAdmin(Admin admin) throws SQLException {
	    System.out.println(INSERT_ADMINS_SQL);
	 
	    try (Connection connection = getConnection();
	         PreparedStatement preparedStatement = connection.prepareStatement(INSERT_ADMINS_SQL)) {
	        
	        preparedStatement.setString(1, admin.getName());
	        preparedStatement.setString(2, admin.getEmail());
	        preparedStatement.setString(3, admin.getPhone());
	        preparedStatement.setDouble(4, admin.getSalary());
	        preparedStatement.setString(5, admin.getDepartment());
	        preparedStatement.setString(6, admin.getDesignation());
	        preparedStatement.setDate(7,admin.getJoiningDate());
 
	        System.out.println(preparedStatement);
	        preparedStatement.executeUpdate();
	    } catch (SQLException e) {
			printSQLException(e);
		}
	}
	
	//Select admins
	public Admin selectAdmin(int id) {
	    Admin admin = null;
	    // Step 1: Establishing a Connection
	    try (Connection connection = getConnection();
	         // Step 2: Create a statement using connection object
	         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ADMIN_BY_ID);) {
	        
	        preparedStatement.setInt(1, id);
	        System.out.println(preparedStatement);
	        
	        // Step 3: Execute the query or update query
	        ResultSet rs = preparedStatement.executeQuery();

	        // Step 4: Process the ResultSet object
	        while (rs.next()) {
	            String name = rs.getString("name");
	            String email = rs.getString("email");
	            String phone = rs.getString("phone");
	            double salary = rs.getDouble("salary");
	            String department = rs.getString("department");
	            String designation = rs.getString("designation");
	            java.sql.Date joiningDate = rs.getDate("joiningDate");
	            
	            // Creating an object
	            admin = new Admin(id, name, email, phone, salary, department, designation,joiningDate);
	        }
	    } catch (SQLException e) {
			printSQLException(e);
		}
	    return admin;
	}
	
	
	
	public List<Admin> selectAllAdmins() {

	    // Using try-with-resources to avoid closing resources (boilerplate code)
	    List<Admin> admins = new ArrayList<>();
	    
	    // Step 1: Establishing a Connection
	    try (Connection connection = getConnection();

	         // Step 2: Create a statement using connection object
	         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_ADMINS);) {

	        System.out.println(preparedStatement);
	        
	        // Step 3: Execute the query or update query
	        ResultSet rs = preparedStatement.executeQuery();

	        // Step 4: Process the ResultSet object.
	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String name = rs.getString("name");
	            String email = rs.getString("email");
	            String phone = rs.getString("phone");
	            double salary = rs.getDouble("salary");
	            String department = rs.getString("department");
	            String designation = rs.getString("designation");
	            java.sql.Date joiningDate = rs.getDate("joiningDate");

	            // Adding  to the list
	            admins.add(new Admin(id, name, email, phone, salary, department, designation,joiningDate));
	        }
	    } catch (SQLException e) {
			printSQLException(e);
		}
	    return admins;
	}
	
	
	//Delete 
	public boolean deleteAdmin(int id) throws SQLException {
	    boolean rowDeleted;
	    try (Connection connection = getConnection();
	         PreparedStatement statement = connection.prepareStatement(DELETE_ADMINS_SQL);) {

	        statement.setInt(1, id);
	        rowDeleted = statement.executeUpdate() > 0;
	    }
	    return rowDeleted;
	}
	
	//Update 
	public boolean updateAdmin(Admin admin) throws SQLException {
	    boolean rowUpdated;
	    try (Connection connection = getConnection();
	         PreparedStatement statement = connection.prepareStatement(UPDATE_ADMINS_SQL);) {

	        statement.setString(1, admin.getName());
	        statement.setString(2, admin.getEmail());
	        statement.setString(3, admin.getPhone());
	        statement.setDouble(4, admin.getSalary());
	        statement.setString(5, admin.getDepartment());
	        statement.setString(6, admin.getDesignation());
	        statement.setDate(7, new java.sql.Date(admin.getJoiningDate().getTime()));
	        statement.setInt(8, admin.getId());

	        rowUpdated = statement.executeUpdate() > 0;
	    }
	    return rowUpdated;
	}

	public List<Admin> searchAdmins(String searchTerm) {
	    List<Admin> results = new ArrayList<>();
	    try (Connection connection = getConnection();
	         PreparedStatement statement = connection.prepareStatement(
	             "SELECT * FROM admin WHERE " +
	             "name LIKE ? OR " +
	             "email LIKE ? OR " +
	             "phone LIKE ? OR " +
	             "department LIKE ? OR " +
	             "designation LIKE ?")) {
	        
	        String searchPattern = "%" + searchTerm + "%";
	        statement.setString(1, searchPattern);
	        statement.setString(2, searchPattern);
	        statement.setString(3, searchPattern);
	        statement.setString(4, searchPattern);
	        statement.setString(5, searchPattern);
	        
	        ResultSet rs = statement.executeQuery();
	        while (rs.next()) {
	            Admin admin = new Admin(
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("email"),
	                rs.getString("phone"),
	                rs.getDouble("salary"),
	                rs.getString("department"),
	                rs.getString("designation"),
	                rs.getDate("joiningDate")
	            );
	            results.add(admin);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return results;
	}

	private void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {
				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();
				}
			}
		}
	}
	
	}




	


	
	
	