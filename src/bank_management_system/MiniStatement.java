package bank_management_system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class MiniStatement extends JFrame{
	
	String pinnumber;
	
	MiniStatement(String pinnumber){
		
		this.pinnumber = pinnumber;
		setLayout(null);
		setTitle("MINI STATEMENT");
		
		JLabel bank = new JLabel("Indian Bank");
		bank.setBounds(150, 20, 100, 20);
		add(bank);
		
		JLabel card = new JLabel();
		card.setBounds(20, 60, 300, 20);
		add(card);
		
		JLabel mini = new JLabel();
		mini.setBounds(20, 100, 400, 100);
		add(mini);
		
		JLabel balance = new JLabel();
		balance.setBounds(20, 200, 300, 20);
		add(balance);
		
		try {
			Conn c = new Conn();
			ResultSet rs = c.s.executeQuery("select * from login where pinnumber = '"+pinnumber+"'");
			while(rs.next()) {
				card.setText("Card Number: "+ rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		
		try {
			int bal =0;
			Conn c = new Conn();
			ResultSet rs = c.s.executeQuery("select * from bank where pinnumber = '"+pinnumber+"'");
			while(rs.next()) {
			   mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><html>");
			   if(rs.getString("type").equals("Deposit")) {
					bal += Integer.parseInt(rs.getString("amount"));
				}else {
					bal -= Integer.parseInt(rs.getString("amount"));
				}
			}
			balance.setText("Your Current Account Balance is Rs" + bal);
		}catch(Exception e) {
			System.out.println(e);
		}
		
		getContentPane().setBackground(Color.WHITE);
		
		setSize(400, 300);
		setLocation(20, 20);
		setVisible(true);	
	}
	
	public static void main(String[] args) {
		new MiniStatement("");
	}
}