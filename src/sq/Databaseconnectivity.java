package sq;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;




public class Databaseconnectivity {

	public static void main(String[] args) {
		// Declare the connection variable
		Connection conn = null;
		Statement stmt = null;

		// Try to establish the connection using the driver, url, username and password
		try {
		  // Load the driver class
		  Class.forName("com.mysql.cj.jdbc.Driver");      //  Class.forName("com.mysql.jdbc.Driver");
		  
		  // Get the connection object
		  conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sakila", "root", "root");
		  
		  // Check if the connection is not null
		  if (conn != null) {
		    // Print a success message
			  stmt = conn.createStatement();
			  //stmt.executeUpdate("CREATE TABLE `sakila`.`Leoul` (id int, name varchar(255))");
			  stmt.executeUpdate("INSERT INTO Leoul (id, name) VALUES (1, 'John')");
			  stmt.executeUpdate("INSERT INTO Leoul (id, name) VALUES (2, 'abel')");
			  stmt.close();
		 
		    System.out.println("Connection established successfully");
		    
		    // Do other things with the connection, such as creating statements, executing queries, etc.
		  }
		  
		// Catch any exceptions that may occur
		} catch (ClassNotFoundException e) {
		  // Handle the exception for the driver class not found
		  e.printStackTrace();
		} catch (SQLException e) {
		  // Handle the exception for the SQL errors
		  e.printStackTrace();
		} finally {
		  // Close the connection in the finally block
		  try {
		    // Check if the connection is not null
		    if (conn != null) {
		      // Close the connection
		      conn.close();
		    }
		  } catch (SQLException e) {
		    // Handle the exception for closing the connection
		    e.printStackTrace();
		  }
		}


	}

}
