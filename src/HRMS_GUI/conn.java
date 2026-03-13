package HRMS_GUI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {
    Connection c;
    Statement s;
    conn (){
    String username = "root";
    String password = "12345678";
    String url = "jdbc:mysql://localhost:3306/hrms_db";
        try{
            c = DriverManager.getConnection( url , username , password );
            s = c.createStatement();
            System.out.println("Connection successful !!(•_•)");
        }catch (Exception e){
            System.out.println(e);
            System.out.println("Failed");
        }
    }

    public static void main(String[] args) {

        new conn();
    }
}


