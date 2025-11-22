package com.jdbc;
import java.sql.*;
public class ContactCreation {
	
	public void createContact() {
		Connection con=DBconnection.openConnection();
		PreparedStatement ps=null;
		String insertQuery="insert into contact(name, phone, email, date)values(?,?,?,?)";
		
		try {
			ps=con.prepareStatement(insertQuery);
			ps.setString(1, "Samson");
			ps.setString(2, "916391737");
			ps.setString(3, "smith@gamil");
			
			java.util.Date d=new java.util.Date();
			long dt=d.getTime();
			java.sql.Date sd=new java.sql.Date(dt);
			
			ps.setDate(4, sd);
			
			//ps.setDate(4, new java.sql.Date(new java.util.Date().getTime()));

			int status=ps.executeUpdate();//it return the value of status in integer form
			if(status>0)
				System.out.println("contact added");
		}
		catch(SQLException e){
			e.printStackTrace();
		
		}
		finally {
			try {
				if(ps!=null)
					ps.close();//it was refering to the table
			    if(con!=null)
			    	con.close();
			}
			catch(SQLException se) {
				se.printStackTrace();
			}
			
		}
		
		
	}
	
	public static void main(String[] args) {
		ContactCreation cc=new ContactCreation();
		cc.createContact();
	}
	

}
