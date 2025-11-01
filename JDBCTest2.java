import java.sql.*;
import java.util.Scanner;

public class JDBCTest2 {

	//Variables	    
	private static final String USERNAME = "cpresser_web";
	private static final String PASSWORD = ""; //do not add a password!
	private static final String SERVER_URL = "jdbc:mysql://cray.cc.gettysburg.edu/f25_cpresser";

	private Connection connection;

	//constructor
	public JDBCTest2(){

		//connect to the database
		try {

			//create a connection
			connection = DriverManager.getConnection (SERVER_URL, USERNAME, PASSWORD);

		}
		catch(SQLException sqle){
			System.err.printf("Unable to connect to database. Message: %s\n", sqle.getMessage());
			connection = null;
		}
		catch(Exception e){
			System.err.printf("Unable to load mysql driver. Check your CLASSPATH. Message: %s\n",
					e.getMessage());
			connection = null;
		}
	}

	public void close(){
		try {
			if(connection != null)
				connection.close();
		}
		catch(SQLException sqle){
			System.err.println(sqle.getMessage());
		}
		finally {
			//used to indicate there is no connection
			connection = null;
		}

	}

	public void printResultSet(ResultSet result) {
		try {
			//get attribute information (meta-data(
			ResultSetMetaData meta = result.getMetaData();

			int columns = meta.getColumnCount();
			int count = 0;
			//go through the results
			//next is used to get the first and next tuples
			while(result.next()) {
				count++;
				for(int i = 1; i <= columns; i++) {
					System.out.printf("%s: %s\n", meta.getColumnLabel(i),
							result.getString(i));
				}
				System.out.println("-----------------------------------");
			}
			System.out.printf("%d results.\n", count);
		}
		catch(SQLException sqle) {
			//sqle.printStackTrace();
			System.err.println(sqle.getMessage());
		}
	}
	
	public void queryTest(String query){
		if(connection == null)
			throw new IllegalStateException("No Database connection.");

		try {
			//query code here

			//create a statement object
			Statement stmt = connection.createStatement();

			//iterate through the tuples
			ResultSet result = stmt.executeQuery(query);
			
			printResultSet(result);
			
			stmt.close();
		}
		catch(SQLException sqle){
			System.err.println("Exception: " + sqle.getMessage());
		}
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {

		JDBCTest2 test = new JDBCTest2();
		test.queryTest("SELECT FNAME, LNAME FROM EMPLOYEE");
		//test.modifyTest("INSERT INTO BILLS VALUES('2025-10-07', 'Clif', 5000)");
		//test.queryTest("CREATE DATABASE new_database");

		Scanner in = new Scanner(System.in);
		System.out.print("Enter a department name: ");
		String line = in.nextLine();

        /*
		 * Injection queries
		 * '
		 * ' -- 
		 * ' OR DEPARTMENT.DNUMBER = 4 -- 
		 * ' UNION SELECT LNAME, SALARY FROM EMPLOYEE -- 
		 * 
		 * One fix: sanitize input: remove ' and -- 
		 * Two fix: prepared statement
		 */
        /*
        In class we demonstrated using our queryTest
        method to perform a SQL injection attack. 
        What input could you use to get an Employee's Full Name,
        SSN , and SALARY from the result?
        Supply the input and the query that was sent to the 
        queryTest method.           
        */
		String sql = "SELECT FNAME, LNAME, SSN, SALARY FROM EMPLOYEE WHERE FNAME LIKE ?";
        String query = String.format(sql, line);

		// String query = String.format("SELECT DNAME, DLOCATION " + 
		// 		"FROM DEPARTMENT NATURAL JOIN DEPT_LOCATIONS " + 
		// 		"WHERE DNAME LIKE '%s'", line);
		
		System.out.println(query);
		
		
		
		test.queryTest(query);
		
		in.close();
		
		test.close();

	}

}

