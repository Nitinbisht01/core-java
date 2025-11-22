package com.jdbc;
import java.util.*;



import java.sql.*;
public class ContactUpdate {

	public void updateContact(String nm,String ph,int id){
		Connection con= DBconnection.openConnection();
		PreparedStatement ps=null;
		String updateQuery="update contact set name=?,phone=? where contact_id=?";
		try {
			ps=con.prepareStatement(updateQuery);
			ps.setString(1, nm);
			ps.setString(2, ph);
			ps.setInt(3, id);
			
			System.out.println("Created query"+ps);
		int updateStatus=	ps.executeUpdate();
		if(updateStatus>0)
			System.out.println("Contact updated sucessfully");
		else System.out.println(id+"Contact doesn't exsist");
			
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
		ContactUpdate cu=new ContactUpdate();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter new Name");
		String nm=sc.nextLine();
		System.out.println("Enter the phone");
		String ph=sc.nextLine();
		System.out.println("Enter the id");
		int id=sc.nextInt();
		cu.updateContact(nm, ph, id);
		sc.close();
	}
	
}
