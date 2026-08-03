package myjdbc;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {
         public static void addEmployee(Employee em) {
        	 String query="insert into Employee values(?,?,?,?)";
        	 try(Connection con=DBConnection.getConnection();
        		PreparedStatement ps=con.prepareStatement(query)){
        		 ps.setInt(1, em.getEmp_id());
        		 ps.setString(2, em.getEmp_name());
        		 ps.setString(3, em.getDepartment());
        		 ps.setDouble(4, em.getSalary());
        		 int rows=ps.executeUpdate();
        		 System.out.println(rows+" rows effected");
        	 }
        	 catch(SQLException e) {
        		 e.printStackTrace();
        	 }
         }
         public static void viewEmployee() {
        	 String query="select * from Employee";
        	 try(Connection con=DBConnection.getConnection();
                 Statement s=con.createStatement()){
        		      ResultSet r=s.executeQuery(query);
        	    	  while(r.next()) {
        	    		System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getInt(4));
        	    	  }
             }
             catch(SQLException e) {
             	 e.printStackTrace();
             }
         }
         public static void searchEmployee() {
        	 String query="select * from Employee where emp_id=?";
        	 Scanner scan=new Scanner(System.in);
        	 try(Connection con=DBConnection.getConnection();
                 PreparedStatement ps=con.prepareStatement(query)){
        		      System.out.println("Enter id to search");
        		      int id=scan.nextInt();
        		      ps.setInt(1,id);
        		      ResultSet r=ps.executeQuery();
        	    	  while(r.next()) {
        	    		System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getInt(4));
        	    	  }
             }
             catch(SQLException e) {
             	 e.printStackTrace();
             }
         }
         public static void deleteEmployee() {
        	 String query="delete from Employee where emp_id=?";
        	 Scanner scan=new Scanner(System.in);
        	 try(Connection con=DBConnection.getConnection();
                 PreparedStatement ps=con.prepareStatement(query)){
        		      System.out.println("enter id to delete");
        		      int id=scan.nextInt();
        		      ps.setInt(1,id);
        		      int rows=ps.executeUpdate();
        	    	  System.out.println(rows+" rows effected");
             }
             catch(SQLException e) {
             	 e.printStackTrace();
             }
         }
         public static void updateEmployee() {
        	 String query="update Employee set emp_name=? where emp_id=?";
        	 Scanner scan=new Scanner(System.in);
        	 try(Connection con=DBConnection.getConnection();
                 PreparedStatement ps=con.prepareStatement(query)){
        		      System.out.println("enter id to update");
        		      int id=scan.nextInt();
        		      ps.setInt(2,id);
        		      System.out.println("enter name to update");
        		      String name=scan.next();
        		      ps.setString(1,name);
        		      int rows=ps.executeUpdate();
        	    	  System.out.println(rows+" rows effected");
             }
             catch(SQLException e) {
             	 e.printStackTrace();
             }
         }
}