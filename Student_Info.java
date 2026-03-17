package com.project.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Student_Info 
{
	//--> Insert the info
	public static void Insert(Scanner scn, Connection con) 
	{ 
		try 
		{
		int id = 0;
		while (true) 
		{
		    System.out.print("Enter Student Id : ");
		    if (scn.hasNextInt()) 
		    {
		        id = scn.nextInt();
		        break;
		    } 
		    else 
		    {
		        System.out.println("Invalid input! Please enter numbers only.");
		        scn.next();
		    }
		}
		String query="select * from stdetails where id="+id+"";
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		System.out.println("checking the id: "+id+" is assigned for a record/not");
		for(int i=0;i<3;i++) 
		{
			System.out.print(".");
			Thread.sleep(1000);
		}
		if(rs.next()) 
		{			
			System.out.println();
			System.out.println("id : "+id+" is already assigned for a record, enter a not assigned id to assign for a record");
			System.out.println("ID\tNAME\tAGE\tCOURSE\tMARKS\tRATING");
			int id1 = rs.getInt(1);
			String name = rs.getString(2);
			int age = rs.getInt(3);
			String course = rs.getString(4);
			String marks = rs.getString(5);
			String rating = rs.getString(6);
			System.out.println("  "+id1+"\t "+name+"\t" +age+ "\t  "+course+"\t  "+marks+ "\t" +rating);
			
		}
		else 
		{
			System.out.print("Enter Student Name : ");
			String name = scn.next();
			int age = 0;
			while (true) 
			{
			    System.out.print("Enter Student Age : ");
			    if (scn.hasNextInt()) 
			    {
			        age = scn.nextInt();
			        break;
			    } 
			    else 
			    {
			        System.out.println("Invalid input! Please enter numbers only.");
			        scn.next();
			    }
			}
		
		System.out.print("Enter Student Course : ");
		String course = scn.next();
		System.out.print("Enter Marks : ");
		double marks = scn.nextDouble();
		String result = "";
		if(marks>=90)
		{
			result = "*";
		}
		else if (marks>=80)
		{
			 result = "1";			
		}
		else if (marks>=70)
		{
			 result = "2";			
		}
		else 
		{
			 result = "Re-mock";			
		}
		
		System.out.println("Result : " + result);
		
		String query1 = "INSERT INTO STDETAILS(ID, NAME, AGE, COURSE, MARKS, RESULT) VALUES (?, ?, ?, ?, ?, ?)";
			PreparedStatement pstmt = con.prepareStatement(query1);
			pstmt.setInt(1,id);
			pstmt.setString(2, name);
			pstmt.setInt(3, age);
			pstmt.setString(4, course);
			pstmt.setDouble(5, marks);
			pstmt.setString(6, result);
			int count = pstmt.executeUpdate();
			if(count!=0)
			{
				System.out.println("Record Updated.");
			}
			else
			{
				System.out.println("Try Again.");
			}
		} 
		}
		catch (SQLException | InterruptedException e) 
		{
			e.printStackTrace();
		}
	}
	// ---> Update the info
	public static void Update(Connection con, Scanner scn)
	{
		int id = 0;
		while (true) 
		{
		    System.out.print("Enter Student Id : ");
		    if (scn.hasNextInt()) 
		    {
		        id = scn.nextInt();
		        break;
		    } 
		    else 
		    {
		        System.out.println("Invalid input! Please enter numbers only.");
		        scn.next();
		    }
		}
		int num = 0;
		while(num!=5)
		{
		System.out.println("Select One to Update");
		System.out.println("1.name\n2.age\n3.course\n4.marks\n5.Exit");
		num = scn.nextInt();
		if(num==1)
		{
			System.out.print("Enter New Name : ");
			String name = scn.next();
			String query = "UPDATE STDETAILS SET NAME =? WHERE ID = ?";
			try 
			{
				PreparedStatement pstmt = con.prepareStatement(query);
				pstmt.setString(1, name);
				pstmt.setInt(2, id);
				int count = pstmt.executeUpdate();
				if(count!=0)
				{
					System.out.println("Named Updated.");
				}
				else
				{
					System.out.println("Try again.");
				}
			} 
			
			catch (SQLException e) 
			{
				e.printStackTrace();
			}	
		}
		
		else if(num==2)
		{
			System.out.print("Enter Updated Age : ");
			int age = scn.nextInt();
			String query = "UPDATE STDETAILS SET AGE =? WHERE ID = ?";
			try 
			{
				PreparedStatement pstmt = con.prepareStatement(query);
				pstmt.setInt(1, age);
				pstmt.setInt(2, id);
				int count = pstmt.executeUpdate();
				if(count!=0)
				{
					System.out.println("Age Updated.");
				}
				else
				{
					System.out.println("Try again.");
				}
			} 
			
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		
		else if(num==3)
		{
			scn.nextLine();
			System.out.print("Enter Course : ");
			String course = scn.next();
			String query = "UPDATE STDETAILS SET COURSE =? WHERE ID = ?";
			try 
			{
				PreparedStatement pstmt = con.prepareStatement(query);
				pstmt.setString(1, course);
				pstmt.setInt(2, id);
				int count = pstmt.executeUpdate();
				if(count!=0)
				{
					System.out.println("Course Updated.");
				}
				else
				{
					System.out.println("Try Again.");
				}
			} 
			catch (SQLException e) {
				e.printStackTrace();
			}
			
		}
		
		else if(num==4)
		{
			System.out.print("Enter New marks : ");
			double marks = scn.nextDouble();
			String result = "";
			if(marks>=90)
			{
				result = "*";
			}
			else if (marks>=80)
			{
				 result = "1";			
			}
			else if (marks>=70)
			{
				 result = "2";			
			}
			else 
			{
				 result = "Re-mock";			
			}
			String query = "UPDATE STDETAILS SET MARKS =?,RESULT=? WHERE ID = ?";
			try 
			{
				PreparedStatement pstmt = con.prepareStatement(query);
				pstmt.setDouble(1, marks);
				pstmt.setString(2, result);
				pstmt.setInt(3, id);
				int count = pstmt.executeUpdate();
				if(count!=0)
				{
					System.out.println("Marks Updated.");
				}
				else
				{
					System.out.println("Try again.");
				}
				
				System.out.println("Result Updated.");
			}			
			catch (SQLException e) 
			{
				e.printStackTrace();
			}
		}
		}
	}
	
	// ---> Delete the records
	public static void Delete(Connection con, Scanner scn)
	{
		int id = 0;
		while (true) 
		{
		    System.out.print("Enter Student Id : ");
		    if (scn.hasNextInt()) 
		    {
		        id = scn.nextInt();
		        break;
		    } 
		    else 
		    {
		        System.out.println("Invalid input! Please enter numbers only.");
		        scn.next();
		    }
		}
		String query = "DELETE FROM STDETAILS WHERE ID = ?";
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(query);
			pstmt.setInt(1, id);
			int count = pstmt.executeUpdate();
			if (count!=0)
			{
				System.out.println("Id "+id+" is deleted.");
			}
			else
			{
				System.out.println("Try again.");
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	// ---> Table
	public static void Display_the_Record(Connection con)
	{
		String query = "SELECT * FROM STDETAILS";
		try 
		{
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(query);
			System.out.println("ID\tNAME\tAGE\tCOURSE\tMARKS\tRATING");
			while (rs.next())
			{
				int id = rs.getInt(1);
				String name = rs.getString(2);
				int age = rs.getInt(3);
				String course = rs.getString(4);
				Double marks = rs.getDouble(5);
				String rating = rs.getString(6);
				System.out.println(id + "\t" +name+ "\t" +age+ "\t" +course+ "\t" + marks+ "\t" +rating);
			}
			stmt.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	// ---> Table with Where Condition
	public static void Get_Unique(Connection con, Scanner scn) 
	{
		int id = 0;
		while (true) 
		{
		    System.out.print("Enter Student Id : ");
		    if (scn.hasNextInt()) 
		    {
		        id = scn.nextInt();
		        break;
		    } 
		    else 
		    {
		        System.out.println("Invalid input! Please enter numbers only.");
		        scn.next();
		    }
		}
			String query = "SELECT * FROM STDETAILS WHERE ID = " +id+ "";
			try 
			{
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				System.out.println("ID\tNAME\tAGE\tCOURSE\tMARKS\tRATING");
				while (rs.next())
				{
					int id1 = rs.getInt(1);
					String name = rs.getString(2);
					int age = rs.getInt(3);
					String course = rs.getString(4);
					double marks = rs.getDouble(5);
					String rating = rs.getString(6);
					System.out.println(id1 + "\t" +name+ "\t" +age+ "\t" +course+ "\t" +marks+ "\t" +rating);
				}
			} 
			catch (SQLException e) 
			{
				e.printStackTrace();
			}		
	}
	
	
	// ---> Exit
	public static void Exit(Connection con) throws InterruptedException
	{

		System.out.println("EXiting the Operation");
		for(int i=0; i<=5; i++)
		{
			Thread.sleep(500);
			System.out.print(".");
			if(i==5)
			{			
			System.out.println("\nThank You for your Support");
			break;			
			}
		}
	
	}
}


