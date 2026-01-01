
//	JDBC -JAVA DATABASE CONNECTIVITY api -INTERFACE between java and sql and connect and communicate with database
//	7 steps to do this 
//	 step 1:import package of sql and java and use jdbc classes like connection,statement etc

import java.sql.*;
public class Main {
 public static void main(String[]args) throws Exception {

//	 step 2:load and register driver,so that java knows which datavbase it is connectinhg
//	 Class.forName(com.mysql.cj.jdbc.Driver);   //optional in new version
	 
//	 step 3:Establish connection --to  connect database  and java
//	 fetching url ,username,password of database to connect database
//	 drivermanager is  class act as interface for driver and user
//	 driver is collection of multiple rdbms 
//	 connection is interface, collect database information and store in it
//	                                       protocol:sub protocol:host name:port no:database name,username of database,password
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/gomudb","root","1234");


//step 4 :Statement is used to execute simple sql queries,it is interface,statement is used when it is simple  queries,it is used when the query is  static(there is no parameters)
//to send sql queries from java  to the databse
//3 types-prepared statement,statement,Callable statement
//prepared statemnent-to execute parameterised queries

//PreparedStatement ps=con.prepareStatement("Select * from employee where id=?");
//ps.setInt(1,101)
//?=placeholder,


//callable statemnt -to call stored procedures in database,multiple sql operations at the thime we use this statement
//CallableStatement ct=con.prepareCall("{call getEmployee(?)}");
//cs.setInt(1,101)

Statement st=con.createStatement();


//step 5:to execute query-select -dql 
//executeUpdate-insert,update,delete-dml
	 ResultSet rs=st.executeQuery("select * from employee");
//step 6:to read data returned from database	 
	while(rs.next()) {
		System.out.println("id is"+rs.getInt(1));
		System.out.println("name is"+rs.getString(2));
		System.out.println("city is"+rs.getString(3));
		System.out.println("salary is"+rs.getInt(4));
		
	}
//	step 7;close connection
	rs.close();
	st.close();
	con.close();
	
 }
}


//1.select type means use executeQuery  2.other than select type use executeUpdate()
//static type of queries-statement ( hardcord value),can use for both selct and other than select

//dynamic type of queries-preparedstatement (not hardcord value),can use for both selct and other than select



