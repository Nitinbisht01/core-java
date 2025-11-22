package com.gui;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class NullLayoutExample implements ActionListener{
	JTextField input,input2;
	JButton login,click1;
	public NullLayoutExample(){
		JFrame frame= new JFrame();
		frame.setLayout(null);
		frame.setSize(600,600);
		JLabel name=new JLabel("user name");
		name.setBounds(20, 20, 100, 30);
		frame.add(name);
		
		
		JLabel password=new JLabel("Password");
		password.setBounds(20, 60, 100, 30);
		frame.add(password);
		 input=new JTextField(30);
		input.setBounds(120,20, 100, 30);
		input.setBackground(new Color(245));
		input.setFont(new Font("Rage Italic",Font.PLAIN,14));
		
		
	     input2=new JTextField(30);
		input2.setBounds(120,60, 100, 30);
		input2.setBackground(new Color(245));
		input2.setFont(new Font("Rage Italic",Font.PLAIN,14));
		
		login=new JButton("login");
		login.setBounds(200,200,100,30);
		
		
		login.addActionListener(this);
		
		
		click1=new JButton("Click it");
		click1.setBounds(100,150,100,30);
		click1.addActionListener(this);
		
		frame.add(login);
		frame.add(click1);
		
		frame.add(input);
		frame.add(input2);
		
		
		frame.setVisible(true);
		
	}
public static void main(String[] args) {
	NullLayoutExample n=new NullLayoutExample();
}

@Override
public void actionPerformed(ActionEvent e) {
	// TODO Auto-generated method stub
	if(e.getSource()==login) {
		String email="admin123@gmail.com";
		String pass="admin123";
	   String userEmail,userPass;
	   userEmail=input.getText();
	   userPass=input2.getText();
	   if(email.equals(userEmail)&&pass.equals(userPass)) {
		   JOptionPane.showMessageDialog(input, "login done");
	   }
	
	}
	else if(e.getSource()==click1) {
		input.setText("");
		input2.setText("");
	}
}
}
