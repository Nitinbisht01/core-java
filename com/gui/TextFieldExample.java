package com.gui;
import java.awt.*;

import javax.swing.*;
public class TextFieldExample {

	public static void main(String[] args) {
		JFrame J1=new JFrame("Feedback Page");
		J1.setSize(600,600);
		J1.setBackground(new Color(285));
		JLabel l1=new JLabel("user Name");
		JTextField input=new JTextField(30);
		input.setForeground(new Color(277));
		input.setFont(new Font("ALGERIAN", Font.ITALIC, 16));
		input.setBackground(Color.CYAN);
		J1.add(input);
		J1.add(l1);
		J1.setLayout(new FlowLayout());
		J1.setVisible(true);
	}

	
}
