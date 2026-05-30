package bank_management_system;

import java.awt.Color;
import java.awt.Image;
import java.awt.Font;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
	
	JButton login, clear, signup;
	JTextField cardTextField; 
	JPasswordField pinTextField; 
	
	Login(){
		
		setTitle("AUTOMAED TELLER MACHINE");
		setLayout(null);// for Center
		
		ImageIcon il= new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
		Image i2=il.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel label=new JLabel(i3);
		label.setBounds(70, 10, 100, 100);
		add(label);
		
		JLabel text = new JLabel("Welcome to ATM");
		text.setFont(new Font("Osward", Font.BOLD, 38));
		text.setBounds(200, 40, 400, 40);
		add(text);
		
		JLabel cardno = new JLabel("Card No:");
		cardno.setFont(new Font("Osward", Font.BOLD, 38));
		cardno.setBounds(200, 150, 200, 30);
		add(cardno);
		
		cardTextField = new JTextField();
		cardTextField.setBounds(400, 155, 250, 30);
		cardTextField.setFont(new Font("Arial",Font.BOLD,14));
		add(cardTextField);
		
		JLabel pin = new JLabel("PIN:");
		pin.setFont(new Font("Osward", Font.BOLD, 38));
		pin.setBounds(200, 220, 200, 30);
		add(pin);
		
		pinTextField = new JPasswordField();
		pinTextField.setBounds(400, 220, 250, 30);
		pinTextField.setFont(new Font("Arial",Font.BOLD,14));
		add(pinTextField);
		
		login = new JButton("SIGN IN");
		login.setBounds(200, 300, 100, 30);
		login.setBackground(Color.BLACK);
		login.setForeground(Color.WHITE);
		login.addActionListener(this);
		add(login);
		
		clear = new JButton("CLEAR");
		clear.setBounds(550, 300, 100, 30);
		clear.setBackground(Color.BLACK);
		clear.setForeground(Color.WHITE);
		clear.addActionListener(this);
		add(clear);
		
		signup = new JButton("SIGN UP");
		signup.setBounds(300, 370, 250, 30);
		signup .setBackground(Color.BLACK);
		signup .setForeground(Color.WHITE);
		signup.addActionListener(this);
		add(signup );
		
		getContentPane().setBackground(Color.WHITE);
		
		setSize(850,500); 
		setVisible(true);
		setLocation(250,150);
	}
	
	public void actionPerformed(ActionEvent ae) { 
		if(ae.getSource() == clear) {
			cardTextField.setText("");
			pinTextField.setText("");
		}
		else if(ae.getSource() == login) {
			
			Conn c = new Conn();
			String cardnumber = cardTextField.getText();
			String pinnumber = pinTextField.getText();
			String query = "select * from login where cardnumber = '"+cardnumber+"' and pinnumber = '"+pinnumber+"'";
			
			try {
				ResultSet rs = c.s.executeQuery(query);
				if(rs.next()) {
					setVisible(false);
					new Transactions(pinnumber).setVisible(true);
				}else {
					JOptionPane.showMessageDialog(null,  "Incorrect Card Number or Pin");
				}
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
        else if(ae.getSource() == signup) { 
			setVisible(false);
			new SignupOne().setVisible(true);
		}
	}
	
	public static void main(String[] args) {
		new Login();
	}
}