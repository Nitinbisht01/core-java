package com.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Calci implements ActionListener {
	JButton a,b,c,d;
	JTextField input,input2;
	
	
	public Calci() {
		JFrame frame =new JFrame("calculator");
		frame.setSize(606,600);
		
		JLabel user=new JLabel("enter no.1");
		user.setBounds(20, 20, 70, 20);
		JLabel user2=new JLabel("enter no.2");
		user2.setBounds(20, 60, 70, 20);
		JLabel user3=new JLabel("result is ");
		user3.setBounds(20, 90, 70, 20);
		input=new JTextField(30);
		input.setBounds(100, 20, 100, 30);
		input2=new JTextField(30);
		input2.setBounds(100, 60, 100, 30);
		
		a=new JButton("+");
		a.setBounds(20, 130, 50, 30);
		a.addActionListener(this);
		b=new JButton("-");
		b.setBounds(20, 180, 50, 30);
		b.addActionListener(this);
		c=new JButton("*");
		c.setBounds(90, 130, 50, 30);
		c.addActionListener(this);
		d=new JButton("/");
		d.setBounds(90,180,50,30);
		d.addActionListener(this);
		
		frame.add(a);
		frame.add(b);
		frame.add(c);
		frame.add(d);
		frame.add(input2);
		frame.add(input);
		frame.add(user2);
		frame.add(user);
		frame.add(user3);
		frame.setLayout(null);
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		Calci n=new Calci();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==a) {
			int sum,a1,b1;
			a1=Integer.parseInt(input.getText());
			b1=Integer.parseInt(input2.getText());
			sum=a1+b1;
			JOptionPane.showMessageDialog(a, sum);
			
			
		}
		else if(e.getSource()==b) {
			int sum,a1,b1;
			a1=Integer.parseInt(input.getText());
			b1=Integer.parseInt(input2.getText());
			sum=a1-b1;
			JOptionPane.showMessageDialog(a, sum);
			
			
		}
		else if(e.getSource()==c) {
			int sum,a1,b1;
			a1=Integer.parseInt(input.getText());
			b1=Integer.parseInt(input2.getText());
			sum=a1*b1;
			
			JOptionPane.showMessageDialog(a, sum);
			
		}
		else if(e.getSource()==d) {
			int sum,a1,b1;
			a1=Integer.parseInt(input.getText());
			b1=Integer.parseInt(input2.getText());
			sum=a1/b1;
			JOptionPane.showMessageDialog(a, sum);
			
			
		}
	}
}
