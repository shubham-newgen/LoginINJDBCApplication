package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DeleteInJdbcApplication {

	public static void main(String[] args) {
		Scanner scanner=null;
		Connection connection=null;
		Statement statement=null;
		int no=0;
		int result=0;
		try
		{
			scanner=new Scanner(System.in);
			System.out.println("enter employee id to delete");
			no=scanner.nextInt();
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employeeschema", "root", "root");
	     if(connection!=null)
	     {
	    	 statement=connection.createStatement();
	     }
	     if(statement!=null)
	     {
	    	 result=statement.executeUpdate("delete from employee where id="+no);
	     }
	     if(result==0)
	     {
	    	 System.out.println("no records found for deletion");
	     }else
	     {
	    	 System.out.println("no of record found for deletion"+result);
	     }
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
			if(statement!=null)
			{
				statement.close();
			}
			if(connection!=null)
			{
			connection.close();
			}
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	}
}
