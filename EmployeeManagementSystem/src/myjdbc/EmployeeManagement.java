package myjdbc;
import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if(con == null)
		    System.out.println("Connection Failed");
		else
			System.out.println("Connection Successfull");
		Scanner scan=new Scanner(System.in);
		int i;
		do {
		System.out.println("Enter\n1:To Insert\n2:To View\n3:To Search\n4:To Delete\n5:To Udate");
		int choice=scan.nextInt();
		switch(choice){
			case 1:System.out.println("enter id");
			       int id=scan.nextInt();
			       System.out.println("enter name");
			       String name=scan.next();
			       System.out.println("enter department");
			       String department=scan.next();
			       System.out.println("enter salary");
			       int salary=scan.nextInt();
				   Employee emp=new Employee(id,name,department,salary);
				   EmployeeDAO.addEmployee(emp);
				   break;
			case 2:EmployeeDAO.viewEmployee();
			       break;
			case 3:EmployeeDAO.searchEmployee();
			       break;
			case 4:EmployeeDAO.deleteEmployee();
			       break;
			case 5:EmployeeDAO.updateEmployee();
			       break;
			default:System.out.println("Invalid choice");
		}
		System.out.println("Enter 0:EXIT\n1:AGAIN\n");
		i=scan.nextInt();
		}while(i==1);
	}
}
package myjdbc;
import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {

	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if(con == null)
		    System.out.println("Connection Failed");
		else
			System.out.println("Connection Successfull");
		Scanner scan=new Scanner(System.in);
		int i;
		do {
		System.out.println("Enter\n1:To Insert\n2:To View\n3:To Search\n4:To Delete\n5:To Udate");
		int choice=scan.nextInt();
		switch(choice){
			case 1:System.out.println("enter id");
			       int id=scan.nextInt();
			       System.out.println("enter name");
			       String name=scan.next();
			       System.out.println("enter department");
			       String department=scan.next();
			       System.out.println("enter salary");
			       int salary=scan.nextInt();
				   Employee emp=new Employee(id,name,department,salary);
				   EmployeeDAO.addEmployee(emp);
				   break;
			case 2:EmployeeDAO.viewEmployee();
			       break;
			case 3:EmployeeDAO.searchEmployee();
			       break;
			case 4:EmployeeDAO.deleteEmployee();
			       break;
			case 5:EmployeeDAO.updateEmployee();
			       break;
			default:System.out.println("Invalid choice");
		}
		System.out.println("Enter 0:EXIT\n1:AGAIN\n");
		i=scan.nextInt();
		}while(i==1);
	}
}