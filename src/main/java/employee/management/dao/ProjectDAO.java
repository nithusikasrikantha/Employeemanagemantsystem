package employee.management.dao;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.util.ArrayList;
	import java.util.List;

import employee.management.model.Project;

	
	public class ProjectDAO {


	    private String jdbcURL = "jdbc:mysql://localhost:3306/management?useUnicode=true&characterEncoding=UTF-8";
		private String jdbcUsername = "root";
		private String jdbcPassword = "bhavana@";

		
		private static final String INSERT_PORJECTS_SQL = "INSERT INTO projects (id,name,head, department,duration) VALUES (?, ?, ?, ?, ?);";

		private static final String SELECT_PROJECT_BY_ID = "SELECT id,name,head, department,duration FROM projects WHERE id = ?;";
		private static final String SELECT_ALL_PROJECTS = "SELECT * FROM projects;";
		private static final String DELETE_PROJECTS_SQL = "DELETE FROM projects WHERE id = ?;";
		private static final String UPDATE_PROJECTS_SQL = "UPDATE projects SET name = ?, head = ?, department = ?, duration = ? WHERE id = ?;";

		public ProjectDAO() {  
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
		
		//Insert 
		public void insertProject(Project project) throws SQLException {
		    System.out.println(INSERT_PORJECTS_SQL);
		    // try-with-resource statement will auto close the connection.
		    try (Connection connection = getConnection();
		         PreparedStatement preparedStatement = connection.prepareStatement(INSERT_PORJECTS_SQL)) {
		        
		        preparedStatement.setString(1, project.getName());
		        preparedStatement.setString(5, project.getHead());
		        preparedStatement.setString(2, project.getDepartment());
		       
		        preparedStatement.setString(5, project.getDuration());
		        
	 
		        System.out.println(preparedStatement);
		        preparedStatement.executeUpdate();
		    } catch (SQLException e) {
				printSQLException(e);
			}
		}
		
		//Select
		public Project selectProject(int id) {
		    Project project = null;
		    // Step 1: Establishing a Connection
		    try (Connection connection = getConnection();
		         // Step 2: Create a statement using connection object
		         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_PROJECT_BY_ID);) {
		        
		        preparedStatement.setInt(1, id);
		        System.out.println(preparedStatement);
		        
		        // Step 3: Execute the query or update query
		        ResultSet rs = preparedStatement.executeQuery();

		        // Step 4: Process the ResultSet object
		        while (rs.next()) {
		            String name = rs.getString("name");
		            String head = rs.getString("head");
		            String department = rs.getString("department");
		            String duration = rs.getString("duration");
		            
		            // Creating an object
		           project = new Project(id, name,head,department,duration);
		        }
		    } catch (SQLException e) {
				printSQLException(e);
			}
		    return project;
		}
		
		
		
		public List<Project> selectAllProjects() {

		    // Using try-with-resources to avoid closing resources (boilerplate code)
		    List<Project> projects = new ArrayList<>();
		    
		    // Step 1: Establishing a Connection
		    try (Connection connection = getConnection();

		         // Step 2: Create a statement using connection object
		         PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_PROJECTS);) {

		        System.out.println(preparedStatement);
		        
		        // Step 3: Execute the query or update query
		        ResultSet rs = preparedStatement.executeQuery();

		        // Step 4: Process the ResultSet object.
		        while (rs.next()) {
		            int id = rs.getInt("id");
		            String name = rs.getString("name");
		            String head = rs.getString("head");
		            String department = rs.getString("department");
		            String duration = rs.getString("duration");

		            // Adding  to the list
		            projects.add(new Project(id, name,head,department,duration));
		        }
		    } catch (SQLException e) {
				printSQLException(e);
			}
		    return projects;
		}
		
		
		//Delete 
		public boolean deleteProject(int id) throws SQLException {
		    boolean rowDeleted;
		    try (Connection connection = getConnection();
		         PreparedStatement statement = connection.prepareStatement(DELETE_PROJECTS_SQL);) {

		        statement.setInt(1, id);
		        rowDeleted = statement.executeUpdate() > 0;
		    }
		    return rowDeleted;
		}
		
		//Update 
		public boolean updateProject(Project project) throws SQLException {
		    boolean rowUpdated;
		    try (Connection connection = getConnection();
		         PreparedStatement statement = connection.prepareStatement(UPDATE_PROJECTS_SQL);) {

		        statement.setString(1,project.getName());
		        statement.setString(2, project.getHead());
		        statement.setString(3, project.getDepartment());
		        statement.setString(4, project.getDuration());
		        statement.setInt(5, project.getId());

		        rowUpdated = statement.executeUpdate() > 0;
		    }
		    return rowUpdated;
		}

		public List<Project> searchProjects(String searchTerm) {
		    List<Project> results = new ArrayList<>();
		    try (Connection connection = getConnection();
		         PreparedStatement statement = connection.prepareStatement(
		             "SELECT * FROM project WHERE " +
		             "name LIKE ? OR " +
		             "head LIKE ? OR " +
		             "duration LIKE ?")) {
		        
		        String searchPattern = "%" + searchTerm + "%";
		        statement.setString(1, searchPattern);
		        statement.setString(2, searchPattern);
		        statement.setString(3, searchPattern);
		        
		        ResultSet rs = statement.executeQuery();
		        while (rs.next()) {
		            Project project = new Project(
		                rs.getInt("id"),
		                rs.getString("name"),
		                rs.getString("head"),
		                rs.getString("department"),
		               
		                rs.getString("duration")
		            );
		            results.add(project);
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

		


		
		
		




