package Week5;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Task1 {
    static final String DB_URL = "jdbc:mysql://localhost/Students";
	static final String USER="root";
	static final String PASS="";
	public static void main(String[] args) {
		System.out.println("connecting");
		try(Connection conn=DriverManager.getConnection(DB_URL,USER,PASS);
				Statement stmt=conn.createStatement();
				){
//			String db="CREATE DATABASE Students";
//			stmt.execute(db);

			String sql = "CREATE TABLE IF NOT EXISTS Students ("
			        + "id INT PRIMARY KEY, "
			        + "name VARCHAR(100), "
			        + "age INT)";			stmt.execute(sql);
			    	String sqls=" INSERT INTO Students VALUES (1, 'Ram', 20)"; 
					stmt.execute(sqls);
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}



