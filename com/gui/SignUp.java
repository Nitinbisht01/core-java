package com.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;
import javax.swing.*;


public class SignUp implements ActionListener{
	JFrame frame;
	JLabel personImg,city,age;
	JButton reset,sign;
	JTextField input,input2,input3,input4;
	public SignUp() {
		 frame=new JFrame("Sgn Up");
		ImageIcon icon=new ImageIcon("src/com/gui/peakpx (3).jpg");
		Image img=icon.getImage();
        Image resized=img.getScaledInstance(400, 400, Image.SCALE_SMOOTH);
        icon=new ImageIcon(resized);
		
		personImg=new JLabel(icon);
		
		personImg.setBounds(30, 30, icon.getIconWidth(), icon.getIconHeight());
		JLabel user=new JLabel("User name");
		user.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		user.setBounds(500, 70, 150, 30);
		user.setForeground(new Color(100,149,237));
		
		JLabel pass=new JLabel("Password");
		pass.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		pass.setBounds(500, 140, 150, 30);
		pass.setForeground(new Color(100,149,237));
		
		city=new JLabel("City Name");
		city.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		city.setBounds(500, 210, 150, 30);
		city.setForeground(new Color(100,149,237));
		
		age=new JLabel("Age");
		age.setFont(new Font("Brush Script MT",Font.PLAIN,32));
		age.setBounds(500, 280, 150, 30);
		age.setForeground(new Color(100,149,237));
		
		input3=new JTextField();
		input3.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input3.setBounds(700, 210, 150, 30);
		
		input4=new JTextField();
		input4.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input4.setBounds(700, 280, 150, 30);
		
		input=new JTextField();
		input.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input.setBounds(700, 70, 150, 30);
		
		input2=new JTextField();
		input2.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		input2.setBounds(700, 140, 150, 30);
		
		
		
		reset=new JButton("Reset");
		reset.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		reset.setBounds(800, 350, 100, 30);
		reset.addActionListener(this);
		
		sign=new JButton("Sign in");
		sign.setFont(new Font("Brush Script MT",Font.PLAIN,24));
		sign.setBounds(600, 350, 100, 30);
		sign.addActionListener(this);
		frame.add(city);
		frame.add(age);
		frame.add(sign);
		frame.add(input3);
		frame.add(input4);
	
		frame.add(reset);
		frame.add(input);
		frame.add(input2);
        frame.add(pass);
		frame.add(user);
		frame.add(personImg);
		frame.setSize(1000, 1000);
		frame.setLayout(null);
		frame.getContentPane().setBackground(new Color(33,33,33));
		frame.setVisible(true);

	}
	public static void main(String[] args) {
		SignUp s=new SignUp();
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==sign)
		{
			
			com.jdbc.newDataCreation ndc=new com.jdbc.newDataCreation(input.getText(), input3.getText(), input2.getText(), Integer.parseInt(input4.getText()));
			String str=ndc.addData();
			JOptionPane.showMessageDialog( city, str);
			
		
		}
	}
	
	
	
}
