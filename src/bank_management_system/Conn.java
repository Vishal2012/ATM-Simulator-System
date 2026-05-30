package bank_management_system;

import java.sql.*;

public class Conn {
	Statement s;
	Connection c;
	 public Conn(){
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem","root","Ahem@9912");
            s = c.createStatement();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
	}	
}