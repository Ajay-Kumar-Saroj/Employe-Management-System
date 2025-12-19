//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.*;
//public class Conn {
//Connection c;
//Statement s;
//    public Conn(){
//       // Connection c;
//        try{
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            c= DriverManager.getConnection("jdbc:mysql:///employeemanagementsystem", "admin", "Pass@839817");
//            s = c.createStatement();
//        }catch (Exception e){
//            e.printStackTrace();
//            //
//        }
//    }
//}
////
//
////package employee.management.system;
////
////import java.sql.*;
////
////public class Conn {
////
////    Connection c;
////    Statement s;
////
////    public Conn () {
////        try {
////            Class.forName("com.mysql.cj.jdbc.Driver");
////            c = DriverManager.getConnection("jdbc:mysql:///employeemanagementsystem", "root", "Pass@839817");
////            s = c.createStatement();
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
////}
////
//
//
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employeemanagementsystem",
                    "root",
                    "Pass@839817"
            );

            s = c.createStatement();   // ✅ VERY IMPORTANT

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
