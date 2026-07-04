package finaljava;
import java.io.PrintWriter;
import java.net.*;
import java.sql.*;
import java.util.Scanner;
class test extends Thread  {
   Socket con;
    public test(Socket con) {
        this.con = con;
    }
  public void run() {
      try {
     
             
          Scanner read = new Scanner(con.getInputStream());
          PrintWriter pw = new PrintWriter(con.getOutputStream(),true);
          int id=Integer.parseInt(read.nextLine())  ;
             String name=null;
             String major=null;
             
            
      Connection con1 = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","hr");
      Statement s1 = con1.createStatement();
      ResultSet rs1 = s1.executeQuery("select std_name,std_major from student where std_id = "+id); 
     if(rs1.next()) {
          name = rs1.getString("std_name");
          major = rs1.getString("std_major"); 
     }
        
             pw.println(name);
             pw.println(major);
             
             } catch(Exception e) {
            e.printStackTrace();
}
}
}
public class server  {
    
    
     public static void main(String[] args) throws Exception {
             ServerSocket socket = new ServerSocket(1502);
             System.out.println("starting...");
        
             while(true) {
              Socket con = socket.accept();
              System.out.println("connected");
             
             test t = new test(con);
             t.start();
             
             }
             
             
              
             
             
             
             

    }
    
}
