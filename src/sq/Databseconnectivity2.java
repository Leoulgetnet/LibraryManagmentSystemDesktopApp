package sq;
import java.sql.*;

public class Databseconnectivity2 {

	public static void main(String[] args) {
		// Import the java.sql package
	

		// Declare the connection and statement variables
		Connection conn = null;
		Statement stmt = null;

		// Try to establish the connection and create the statement
		try {
		  // Get the connection object using the driver, url, username and password
		  conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sakila", "root", "root");
		  
		  // Create the statement object using the connection object
		  stmt = conn.createStatement();
		  stmt.executeUpdate("INSERT INTO new_table (id, name) VALUES (1, 'John')");

		  stmt.close();
		  
		  
		  // Do other things with the statement, such as executing queries, updating data, etc.
		  
		// Catch any exceptions that may occur
		} catch (SQLException e) {
		  // Handle the SQL errors
		  e.printStackTrace();
		} finally {
		  // Close the statement and connection in the finally block
		  try {
		    // Check if the statement is not null
		    if (stmt != null) {
		      // Close the statement
		      stmt.close();
		    }
		    
		    // Check if the connection is not null
		    if (conn != null) {
		      // Close the connection
		      conn.close();
		    }
		  } catch (SQLException e) {
		    // Handle the errors for closing the resources
		    e.printStackTrace();
		  }
		}

	}

}
