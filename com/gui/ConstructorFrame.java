package com.gui;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;

import javax.swing.*;

public class ConstructorFrame implements ActionListener {
	JButton click,click1;

	public ConstructorFrame(){
		JFrame frame1=new JFrame("Const..");
		
		click=new JButton("Click");
		click.setBounds(100,100,100,30);
		
		
		click.addActionListener(this);
		
		click1=new JButton("Click it");
		click1.setBounds(100,150,100,30);
		click1.addActionListener(this);
		
		frame1.add(click);
		frame1.add(click1);
		
		
		frame1.setSize(400,600);
		frame1.setLayout(null);
		frame1.setVisible(true);
		
		
	}
	
	public static void main(String[] args) {
		ConstructorFrame cf=new ConstructorFrame();
		
	}
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==click) {
		JOptionPane.showConfirmDialog(null, "Welcome");
	}
		else if(e.getSource()==click1) {
			JOptionPane.showConfirmDialog(null, "click1");
		}
	}
}
