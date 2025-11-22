package com.gui;

import java.awt.*;

import javax.swing.*;

public class FirstFrame {
public static void main(String[] args) {
	JFrame frame=new JFrame("first frame");
	frame.setSize(400,500);
	
	frame.setLayout(new FlowLayout());
	
	
	JLabel label1=new JLabel();
	
	label1.setForeground(new Color(255));
	
	label1.setText("user id");
	JLabel passWord=new JLabel("Password");
	
	
	
	frame.add(label1);
	frame.add(passWord);
	frame.add(new JLabel("Email"));
	
	frame.setVisible(true);
}
}
