package com.gui;

import java.awt.*;

import javax.swing.*;


public class ImageExample {

	
	public ImageExample() {
		JFrame frame=new JFrame();
		ImageIcon icon = new ImageIcon("src/com/gui/peakpx (3).jpg");
         Image img=icon.getImage();
         Image resized=img.getScaledInstance(500, 500, Image.SCALE_SMOOTH);
         icon=new ImageIcon(resized);
         
         
		

	
		
		
		JLabel j=new JLabel(icon);
		j.setBounds(0,0,icon.getIconWidth(),icon.getIconHeight());
		frame.add(j);
		
		
		frame.setSize(1200, 1200);
		frame.setLayout(null);
		frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		new ImageExample();
	}
}
