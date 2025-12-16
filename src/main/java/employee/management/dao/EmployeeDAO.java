package employee.management.dao;

import employee.management.model.Employee;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;




public class EmployeeDAO {
	private String jdbcURL = "jdbc:mysql://localhost:3306/management?useUnicode=true&characterEncoding=UTF-8";
	private String jdbcUsername = "root";
	private String jdbcPassword = "bhavana@";

	
	private static final String INSERT_EMPLOYEES_SQL = "INSERT INTO employees (name, email, phone, salary, department, designation, joiningDate) VALUES (?, ?, ?, ?, ?, ?, ?);";

	private static final String SELECT_EMPLOYEE_BY_ID = "SELECT id, name, email, phone, salary, department, designation, joiningDate FROM employees WHERE id = ?;";
	private static final String SELECT_ALL_EMPLOYEES = "SELECT * FROM employees;";
	private static final String DELETE_EMPLOYEES_SQL = "DELETE FROM employees WHERE id = ?;";
	private static final String UPDATE_EMPLOYEES_SQL = "UPDATE employees SET name = ?, email = ?, phone = ?, salary = ?, department = ?, designation = ?, joiningDate = ? WHERE id = ?;";

	public EmployeeDAO() {  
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
	
	//Insert in to employee
	public void insertEmployee(Employee employee) throws SQLException {
	    System.out.println(INSERT_EMPLOYEES_SQL);
	   
	    try (Connection connection = getConnection();
	         PreparedStatement preparedStatement = connection.prepareStatement(INSERT_EMPLOYEES_SQL)) {
	        
	        preparedStatement.setString(1, employee.getName());
	        preparedStatement.setString(2, employee.getEmail());
	        preparedStatement.setString(3, employee.getPhone());
	        preparedStatement.setDouble(4, employee.getSalary());
	        preparedStatement.setString(5, employee.getDepartment());
	        preparedStatement.setString(6, employee.getDesignation());
	        preparedStatement.setDate(7,employee.getJoiningDate());

	        System.out.println(preparedStatement);
	        preparedStatement.executeUpdate();
	    } catch (SQLException e) {
			printSQLException(e);
		}
	}
	
	//Select employee
	public Employee selectEmployee(int id) {
	    Employee employee = null;
	    // Step 1: Establishing a Connection
	    try (Connection connection = getConnection();
	         // Step 2: Create a statement using connection object
	         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_EMPLOYEE_BY_ID);) {
	        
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
	            
	            // Creating an Employee object
	            employee = new Employee(id, name, email, phone, salary, department, designation,joiningDate);
	        }
	    } catch (SQLException e) {
			printSQLException(e);
		}
	    return employee;
	}
	
	
	//Select all employees
	public List<Employee> selectAllEmployees() {

	    // Using try-with-resources to avoid closing resources (boilerplate code)
	    List<Employee> employees = new ArrayList<>();
	    
	    // Step 1: Establishing a Connection
	    try (Connection connection = getConnection();

	         // Step 2: Create a statement using connection object
	         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_EMPLOYEES);) {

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

	            // Adding the employee to the list
	            employees.add(new Employee(id, name, email, phone, salary, department, designation,joiningDate));
	        }
	    } catch (SQLException e) {
			printSQLException(e);
		}
	    return employees;
	}
	
	
	//Delete employee
	public boolean deleteEmployee(int id) throws SQLException {
	    boolean rowDeleted;
	    try (Connection connection = getConnection();
	         PreparedStatement statement = connection.prepareStatement(DELETE_EMPLOYEES_SQL);) {

	        statement.setInt(1, id);
	        rowDeleted = statement.executeUpdate() > 0;
	    }
	    return rowDeleted;
	}
	
	//Update employee
	public boolean updateEmployee(Employee employee) throws SQLException {
	    boolean rowUpdated;
	    try (Connection connection = getConnection();
	         PreparedStatement statement = connection.prepareStatement(UPDATE_EMPLOYEES_SQL);) {

	        statement.setString(1, employee.getName());
	        statement.setString(2, employee.getEmail());
	        statement.setString(3, employee.getPhone());
	        statement.setDouble(4, employee.getSalary());
	        statement.setString(5, employee.getDepartment());
	        statement.setString(6, employee.getDesignation());
	        statement.setDate(7, new java.sql.Date(employee.getJoiningDate().getTime()));
	        statement.setInt(8, employee.getId());

	        rowUpdated = statement.executeUpdate() > 0;
	    }
	    return rowUpdated;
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

	


	
	
	

