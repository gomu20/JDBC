//crud operations

import java.sql.*;
public class Crud {
public static void main(String[] args) throws Exception {
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/gomudb","root","1234");
//1.	create table
String query1="create table if not exists student1 (name varchar(30),id int)";
Statement st1=con.createStatement();
st1.executeUpdate(query1);
//	
//	2.update /insert
	String query2="insert into student1    (name,id) values ('gomu','27')";
	Statement st2=con.createStatement();
	
	st2.executeUpdate(query2);
	
//	3.read
	String query3="select * from student1";
	Statement st3=con.createStatement();
	ResultSet rs=st3.executeQuery(query3);
	
	while(rs.next()) {
	System.out.println("name is "+ rs.getString(1));
	System.out.println("id is "+ rs.getInt(2));
	}
	
	
//	delete
	String query4="delete  from student1 where id=?";
	PreparedStatement pt1=con.prepareStatement(query4);
	pt1.setInt(1, 27);
	int rows=pt1.executeUpdate();
	System.out.println("rows deleted "+rows);
	st1.close();
	st2.close();
	
	st3.close();
	pt1.close();
	con.close();
	
	
}
}
