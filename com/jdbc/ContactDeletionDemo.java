package com.jdbc;
import java.sql.*;
import java.util.Scanner;
public class ContactDeletionDemo {

	public void deleteContact(int id)
	{
		Connection con =DBconnection.openConnection();
		PreparedStatement ps=null;
		String deleteQuery="delete from contact where contact_id=?";
		try {
			ps=con.prepareStatement(deleteQuery);
			ps.setInt(1, id);
			int deleteStatus=ps.executeUpdate();
			if(deleteStatus>0)
				System.out.println("Contact deleted Successfully");
			else
				System.out.println(id+"contact do not exsist");
		}
		catch(SQLException se) {
			se.printStackTrace();
				
		}
		finally {
			
				try {
					if(ps!=null)
					ps.close();
					
					if(con!=null)
						con.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
	}
	public static void main(String[] args) {
		ContactDeletionDemo cd= new ContactDeletionDemo();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Contact id ");
		int id=sc.nextInt();
		cd.deleteContact(id);
	}
}
