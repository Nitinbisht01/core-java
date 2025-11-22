package com.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

import javax.swing.*;




public class AccessMangmentSystem implements ActionListener {
	
	JLabel personImg;
	JButton login,reset,sign;
	JTextField input,input2;
	public AccessMangmentSystem() {
		JFrame frame=new JFrame("Acess Managment");
		ImageIcon icon=new ImageIcon("C:\\Users\\Nitin\\OneDrive\\Desktop\\core java\\Javalearning\\src\\com\\gui\\jiju.jpg");
		personImg=new JLabel(icon);
		personImg.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
		personImg.setBounds(10, 10, icon.getIconWidth(), icon.getIconHeight());
		JLabel user=new JLabel("User name");
		user.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		user.setBounds(500, 70, 150, 30);
		JLabel pass=new JLabel("Password");
		pass.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		pass.setBounds(500, 140, 150, 30);
		
		input=new JTextField();
		input.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input.setBounds(700, 70, 150, 30);
		
		input2=new JTextField();
		input2.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input2.setBounds(700, 140, 150, 30);
		
		login=new JButton("Login");
		login.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		login.setBounds(600, 210, 100, 30);
		login.addActionListener(this);
		reset=new JButton("Reset");
		reset.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		reset.setBounds(800, 210, 100, 30);
		reset.addActionListener(this);
		
		sign=new JButton("Sign in");
		sign.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		sign.setBounds(800, 400, 100, 30);
		sign.addActionListener(this);
		
		frame.add(sign);
		frame.add(login);
		frame.add(reset);
		frame.add(input);
		frame.add(input2);
        frame.add(pass);
		frame.add(user);
		frame.add(personImg);
		frame.setSize(1000, 1000);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		AccessMangmentSystem a=new AccessMangmentSystem();
	}
	
	
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==login) {
			String userName="Karan";
			String userPass="Karan123";
			if(userName.equals(input.getText())&& userPass.equals(input2.getText())) {
			
				JOptionPane.showMessageDialog(login, "Login Successfully");
		}
			else {
			
				JOptionPane.showMessageDialog(login, "Enter Correct ID");
				
			}
			input.setText("");
			input2.setText("");
			
			
			
		}
		else if(e.getSource()==reset) {
			input.setText("");
			input2.setText("");
		}
		else if(e.getSource()==sign) {
			SignUp s1=new SignUp();
		}
		
	}
	
	

}
