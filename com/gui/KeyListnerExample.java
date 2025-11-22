package com.gui;

import java.awt.event.*;
import java.awt.event.KeyListener;

import javax.swing.*;

public class KeyListnerExample implements KeyListener {
	JTextField input;
	
	public KeyListnerExample() {
		JFrame frame=new JFrame();
		input=new JTextField();
		
		input.setBounds(100, 30, 200, 40);
		input.addKeyListener(this);
		
		
		frame.add(input);
		frame.setSize(500,500);
		frame.setLayout(null);
		frame.setVisible(true);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new KeyListnerExample();

	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		char ch=e.getKeyChar();
		if(!Character.isDigit(ch)) {
			e.consume();
		}
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

}
