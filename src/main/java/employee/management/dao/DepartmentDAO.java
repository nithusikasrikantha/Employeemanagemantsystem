package employee.management.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import employee.management.model.Department;





public class DepartmentDAO {
	private String jdbcURL = "jdbc:mysql://localhost:3306/management?useSSL=false";
	private String jdbcUsername = "root";
	private String jdbcPassword = "bhavana@";

	private static final String INSERT_DEPARTMENTS_SQL = "INSERT INTO departments" + "  (name, location, dephead) VALUES "
			+ " (?, ?, ?);";

	private static final String SELECT_DEPARTMENT_BY_ID = "select id,name,location,dephead from departments where id =?";
	private static final String SELECT_ALL_DEPARTMENTS = "select * from departments";
	private static final String DELETE_DEPARTMENTS_SQL = "delete from departments where id = ?;";
	private static final String UPDATE_DEPARTMENTS_SQL = "update departments set name = ?,location= ?, dephead =? where id = ?;";

	public DepartmentDAO() {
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

	public void insertDepartment(Department department) throws SQLException {
		System.out.println(INSERT_DEPARTMENTS_SQL);
		
		try (Connection connection = getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT_DEPARTMENTS_SQL)) {
			preparedStatement.setString(1, department.getName());
			preparedStatement.setString(2, department.getLocation());
			preparedStatement.setString(3, department.getDephead());
			System.out.println(preparedStatement);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			printSQLException(e);
		}
	}

	public Department selectDepartment(int id) {
		Department department = null;
		// Step 1: Establishing a Connection
		try (Connection connection = getConnection();
				// Step 2:Create a statement using connection object
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT_DEPARTMENT_BY_ID);) {
			preparedStatement.setInt(1, id);
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				String name = rs.getString("name");
				String location = rs.getString("location");
				String dephead = rs.getString("dephead");
				department = new Department(id, name, location, dephead);
			}
		} catch (SQLException e) {
			printSQLException(e);
		}
		return department;
	}

	public List<Department> selectAllDepartments() {

		// using try-with-resources to avoid closing resources (boiler plate code)
		List<Department> departments = new ArrayList<>();
		// Step 1: Establishing a Connection
		try (Connection connection = getConnection();

				// Step 2:Create a statement using connection object
			PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_DEPARTMENTS);) {
			System.out.println(preparedStatement);
			// Step 3: Execute the query or update query
			ResultSet rs = preparedStatement.executeQuery();

			// Step 4: Process the ResultSet object.
			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String location = rs.getString("location");
				String dephead = rs.getString("dephead");
				departments.add(new Department(id, name, location, dephead));
			}
		} catch (SQLException e) {
			printSQLException(e);
		}
		return departments;
	}

	public boolean deleteDepartment(int id) throws SQLException {
		boolean rowDeleted;
		try (Connection connection = getConnection();
				PreparedStatement statement = connection.prepareStatement(DELETE_DEPARTMENTS_SQL);) {
			statement.setInt(1, id);
			rowDeleted = statement.executeUpdate() > 0;
		}
		return rowDeleted;
	}

	public boolean updateDepartment(Department department) throws SQLException {
		boolean rowUpdated;
		try (Connection connection = getConnection();
				PreparedStatement statement = connection.prepareStatement(UPDATE_DEPARTMENTS_SQL);) {
			statement.setString(1, department.getName());
			statement.setString(2, department.getLocation());
			statement.setString(3, department.getDephead());
			statement.setInt(4, department.getId());

			rowUpdated = statement.executeUpdate() > 0;
		}
		return rowUpdated;
	}

	public List<Department> searchDepartments(String searchTerm) {
		List<Department> results = new ArrayList<>();
		try (Connection connection = getConnection();
			 PreparedStatement statement = connection.prepareStatement(
				 "SELECT * FROM department WHERE " +
				 "name LIKE ? OR " +
				 "location LIKE ? OR " +
				 "dephead LIKE ?")) {
			
			String searchPattern = "%" + searchTerm + "%";
			statement.setString(1, searchPattern);
			statement.setString(2, searchPattern);
			statement.setString(3, searchPattern);
			
			ResultSet rs = statement.executeQuery();
			while (rs.next()) {
				Department department = new Department(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getString("location"),
					rs.getString("dephead")
				);
				results.add(department);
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

