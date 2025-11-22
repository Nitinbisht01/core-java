package com.gui;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class NewLoginPage implements ActionListener {
	JButton btn;
	JTextField a;
	public NewLoginPage() {
		JFrame frame=new JFrame("Input Message");
		frame.setSize(606,600);
		 a=new JTextField(30);
		a.setBounds(100, 100, 100, 30);
		a.setForeground(new Color(255));
		a.setFont(new Font("Brush Stroke",Font.PLAIN,16));
		frame.add(a);
		
		btn=new JButton("print");
		btn.setBounds(200, 200, 100, 30);
		btn.addActionListener(this);
		
		
		frame.add(btn);
		frame.setLayout(null);
		frame.setVisible(true);
		
	}
	public static void main(String[] args) {
		NewLoginPage n=new NewLoginPage();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(btn,a.getText());
	}

}
