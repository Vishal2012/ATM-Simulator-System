package bank_management_system;

import java.awt.Color;
import java.awt.Image;
import java.awt.Font;
import javax.swing.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener{
	
	JButton change, back;
	JPasswordField pin, repin;
	String pinnumber;
	
	PinChange(String pinnumber){
		
		this.pinnumber = pinnumber;
		setLayout(null);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
		Image i2 = i1.getImage().getScaledInstance(900, 750, Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(0, 0, 900, 750);
		add(image);
		
		JLabel text = new JLabel("CHANGE YOUR PIN");
		text.setBounds(250,235, 500, 35);
		text.setForeground(Color.WHITE);
		text.setFont(new Font("System",Font.BOLD, 16));
		image.add(text);
		
		JLabel pintext = new JLabel("NEW PIN");
		pintext.setBounds(165, 280, 180, 20);
		pintext.setForeground(Color.WHITE);
		pintext.setFont(new Font("System",Font.BOLD, 16));
		image.add(pintext);
		
		pin = new JPasswordField();
		pin.setFont(new Font("Raleway",Font.BOLD, 16));
		pin.setBounds(330, 280, 180, 20);
		image.add(pin);
		
		JLabel repintext = new JLabel("Re- Enter New Pin");
		repintext.setBounds(165,310, 180, 20);
		repintext.setFont(new Font("System",Font.BOLD, 16));
		repintext.setForeground(Color.WHITE);
		image.add(repintext);
		
		repin = new JPasswordField();
		repin.setFont(new Font("Raleway",Font.BOLD, 16));
		repin.setBounds(330, 310, 180, 20);
		image.add(repin);
		
		change = new JButton("CHANGE");
		change.setBounds(355, 403, 150, 25);
		change.addActionListener(this);
		image.add(change);
		
		back = new JButton("BACK");
		back.setBounds(355, 431, 150, 25);
		back.addActionListener(this);
		image.add(back);

		setSize(900, 750);
		setLocation(230, 0);
		setUndecorated(true);
		setVisible(true);
	}
	
	 public void actionPerformed(ActionEvent ae) {
		 if(ae.getSource() == change) {
			 try {
				 String npin = pin.getText();
				 String rpin = repin.getText();
				 
				 if(!npin.equals(rpin)) {
					 JOptionPane.showMessageDialog(null, "Entered PIN does not match");
					 return;
				 }
				 
				 if(npin.equals("")) {
					 JOptionPane.showMessageDialog(null, "Please enter new PIN");
					 return; 
				 }
				 if(rpin.equals("")) {
					 JOptionPane.showMessageDialog(null, "Please re-Enter new PIN");
					 return; 
				 }
				 
				 Conn c = new Conn();
				 String query1 = "update bank set pinnumber = '"+rpin+"' where pinnumber = '"+pinnumber+"'";
				 String query2 = "update login set pinnumber = '"+rpin+"' where pinnumber = '"+pinnumber+"'";
				 String query3 = "update signupthree set pinnumber = '"+rpin+"' where pinnumber = '"+pinnumber+"'";
				 
				 c.s.executeUpdate(query1);
				 c.s.executeUpdate(query2);
				 c.s.executeUpdate(query3);
				 
				 JOptionPane.showMessageDialog(null, "PIN Changed Successfully");
				 
				 setVisible(false);
				 new Transactions(rpin).setVisible(true);
				 
			 }catch(Exception e){
				 System.out.println(e);
			 }  
		 }else {
			 setVisible(false);
			 new Transactions(pinnumber).setVisible(true);
		 }
	}
	
	public static void main(String[] args) {
		
		new PinChange("");
		
	}

}