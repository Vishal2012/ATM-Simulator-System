package bank_management_system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener {

	JButton deposit, back;
	JTextField amount;
	String pinnumber;

	Deposit(String pinnumber) {
			
		this.pinnumber = pinnumber;
		setLayout(null);

		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
		Image i2 = i1.getImage().getScaledInstance(900, 750, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 900, 750);
		add(image);

		JLabel text = new JLabel("Enter the amount you want to Deposit");
		text.setBounds(190, 240, 400, 20);
		text.setForeground(Color.WHITE);
		text.setFont(new Font("System", Font.BOLD, 16));
		image.add(text);

		amount = new JTextField();
		amount.setFont(new Font("Raleway", Font.BOLD, 22));
		amount.setBounds(190, 280, 300, 25);
		image.add(amount);

		deposit = new JButton("Deposit");
		deposit.setBounds(355, 403, 150, 25);
		deposit.addActionListener(this);
		image.add(deposit);

		back = new JButton("Back");
		back.setBounds(355, 431, 150, 25);
		back.addActionListener(this);
		image.add(back);

		setSize(900, 750);
		setLocation(230, 0);
		setVisible(true);
	}

	public void actionPerformed(ActionEvent ae) {
		if (ae.getSource() == deposit) {
			String number = amount.getText();
			Date date = new Date();
			if (number.equals("")) {
				JOptionPane.showMessageDialog(null, "Please enter the amount you want to Deposit");
			} else {
				try {
					Conn c = new Conn();
					String query = "insert into bank Values('" + pinnumber + "', '" + date + "','Deposit', '" + number
							+ "')";
					c.s.executeUpdate(query);
					JOptionPane.showMessageDialog(null, "Rs " + number + " Deposited Successfully");
					setVisible(false);
					new Transactions(pinnumber).setVisible(true);
				} catch (Exception e) {
					System.out.println(e);
				}
			}
		} else if (ae.getSource() == back) {
			setVisible(false);
			new Transactions(pinnumber).setVisible(true);
		}
	}

	public static void main(String[] args) {

		new Deposit("");

	}
}