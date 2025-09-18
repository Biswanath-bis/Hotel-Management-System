package CRUDOPERATION;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateDataByJdbc {
        public static void main(String[] args) {
            String url="jdbc:mysql://localhost:3306/mydatabase";
            String user="root";
            String password ="Maa#@12";
            String query="UPDATE Employees \n"+
                    "SET job_title='Dental Doctor',salary=300000\n"+
                    "Where id = 3;";

            try{
                Class.forName("com.mysql.jdbc.Driver");
            }catch (ClassNotFoundException e){
                System.out.println(e.getMessage());
            }
            try(Connection con  = DriverManager.getConnection(url,user,password)){
                Statement stmt = con.createStatement();
                int affectedRows= stmt.executeUpdate(query);

                if(affectedRows>0){
                    System.out.println("Update successfull affectedRows "+ affectedRows);
                }else {
                    System.out.println("Update failed");
                }


            }catch (SQLException e){
                System.out.println(e.getMessage());
            }



        }
    }


