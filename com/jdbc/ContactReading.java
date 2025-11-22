package com.jdbc;

import java.sql.*;

import java.util.*;


public class ContactReading {
	public void readContact()
	{
		Connection con=DBconnection.openConnection();
				PreparedStatement ps=null;
		ResultSet rs=null;//it is used to hold the resultant dataset by Returned
		String selectQuery="select* from contact";
		try {
			ps=con.prepareStatement(selectQuery);
		rs=	ps.executeQuery();
		while(rs.next()) {
			String nm=rs.getString("name");
			String em=rs.getString("email");
			String ph=rs.getString("phone");
			String date=rs.getString("date");
			System.out.println("\t"+nm+"\t"+em+ph+date);
		}
			
		}
		catch(SQLException se) {
			se.printStackTrace();
		}
		finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}
			catch(SQLException se){
				se.printStackTrace();
			}
		}
		
	}
	public static void main(String[] args) {
		ContactReading cr=new ContactReading();
		cr.readContact();
				
	}

}
