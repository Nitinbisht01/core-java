package com.jdbc;
import java.sql.*;

public class newDataCreation {
	String Name,City,Pass,rs;
	int age;
	

	public newDataCreation(String name, String city, String pass, int age) {
		
		this.Name = name;
		this.City = city;
		this.Pass = pass;
		this.age = age;
	}


	public String addData() {
		
		Connection con=DBconnection.openConnection();
		PreparedStatement ps=null;
		String insertQuery="insert into newdata( name, pass, city, age)values(?,?,?,?)";
		
		try
		{
			ps=con.prepareStatement(insertQuery);
			ps.setString(1, Name);
			ps.setString(2, Pass);
			ps.setString(3, City);
			ps.setInt(4, age);
			int status=ps.executeUpdate();
			if (status>0){
				rs="Data added";
			}
			else 
				rs="there is some problem can you share the data again";
			
			
		}
		catch(SQLException se)
		{
			se.printStackTrace();
		}
		finally {
			 {
				try {if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
			
			
		}
		
		return rs;	
	}
}
