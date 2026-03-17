package com.project.Student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class mainOfStudent 
{
	private static String dburl = "jdbc:mysql://localhost:3306/student";
	private static String user = "root";
	private static String password = "1234";
	public static void main(String[] args) throws InterruptedException 
	{
		Connection con = null;
		Scanner scn = new Scanner(System.in); 
		int choice = 0;
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loading Successfully...");
			con = DriverManager.getConnection(dburl, user, password);
			if(con!=null)
			{
				System.out.println("Connection Established...");
			}
			else
			{
				System.out.println("Conection not Established...");
			}
			while(choice!=6)
			{
				System.out.println("Please Select any One Option");
				System.out.println("1.Insert\n2.Update\n3.Delete\n4.Display the Table \n5.Get Unique data from table \n6.Exit");
				System.out.print("choice : ");
				choice = scn.nextInt();
				switch(choice)
				{
					case 1 : Student_Info.Insert(scn,con);
					break;
					
					case 2 : Student_Info.Update(con, scn);
					break;
					
					case 3: Student_Info.Delete(con, scn);
					break;
					
					case 4: Student_Info.Display_the_Record(con);
					break;
					
					case 5: Student_Info.Get_Unique(con, scn);
					break;
					
					case 6: Student_Info.Exit(con); 
					break;
					
					default : System.out.println("Invalid Choice");
				}
			}
		} 
		catch (ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
	}
}
