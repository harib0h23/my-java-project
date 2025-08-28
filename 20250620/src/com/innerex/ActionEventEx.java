package com.innerex;

import java.awt.*;
import java.awt.event.*;

public class ActionEventEx extends Frame implements ActionListener{
	
	private TextField tf = new TextField(10);
	
	public ActionEventEx() {
		super("익명클래스이벤트");
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});		
		setSize(500, 500);
		setVisible(true);
		setLayout(new FlowLayout());
		add(tf);
		tf.addActionListener(this);
		setSize(300, 300);
		setVisible(true);
	}
	public static void main(String[] args) {
		
		new ActionEventEx();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==tf) {
			String imsi = tf.getText();
			System.out.println("메세지 : "+imsi);
			tf.setText("");
		}
	}

}
