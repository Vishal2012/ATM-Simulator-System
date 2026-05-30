package bank_management_system;

import java.awt.Color;
import java.awt.Image;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener{

	String pinnumber;
	JButton back;
	
	BalanceEnquiry(String pinnumber){
		
		this.pinnumber = pinnumber;
		setLayout(null);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
		Image i2 = i1.getImage().getScaledInstance(900, 750, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 900, 750);
		add(image);
		
		back = new JButton("Back");
		back.setBounds(355, 431,150, 25);
		back.addActionListener(this);
		image.add(back);
		
		Conn c = new Conn();
		int balance = 0;
		try {
			ResultSet rs = c.s.executeQuery("select * from bank where pinnumber = '"+pinnumber+"' ");
		
			while(rs.next()) {
				if(rs.getString("type").equals("Deposit")) {
					balance += Integer.parseInt(rs.getString("amount"));
				}else {
					balance -= Integer.parseInt(rs.getString("amount"));
				}
			}
		}
		catch(Exception e) {
				System.out.println(e);
		}
		
		JLabel text = new JLabel("Your Current Account balance is Rs  " +balance);
		text.setForeground(Color.WHITE);
		text.setBounds(170, 250, 400, 35);
		image.add(text);
		
		setSize(900,750);
		setLocation(230,0);
		setUndecorated(true);
		setVisible(true);
	}
	
	public void actionPerformed(ActionEvent ae) {
		setVisible(false);
		new Transactions(pinnumber).setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new BalanceEnquiry("");
		
	}
}