package com.jdbc;
import java.sql.*;
public class DBconnection {
	//in java you can make object using factory methods for abstract or those classes which we cannot make the class using new keyword
	//for name factory method for driver class

	private static Connection con;
	public static Connection openConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");//type -4 driver
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/contactdb",
					"root","root");
			//1->sub protocol jdbc:mysql
			//localhost is name and ip address of the machine where db has been installed
			//3306 port no. of mysql 
			//contactdb database name
			//5 mysql user name my sql password
			//conection string/connection URL
			//con hold the reference/address of contactdb   
			
		}
		catch(SQLException|ClassNotFoundException cse){
			cse.printStackTrace();
		}
		return con;
	}
	
	/*public static void main(String[] args) {
		Connection connection=openConnection();
		System.out.println(connection);
	}
	*/
}
