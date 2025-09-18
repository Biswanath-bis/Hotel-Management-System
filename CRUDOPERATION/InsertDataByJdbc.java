package CRUDOPERATION;

import java.sql.*;

public class InsertDataByJdbc {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String user="root";
        String password ="Maa#@12";
        String query="insert into Employees(id,Name,job_title,salary) values(4,'random','singer',200000)";

       try{
          Class.forName("com.mysql.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
       try(Connection con  =DriverManager.getConnection(url,user,password)){
           Statement stmt = con.createStatement();
           int affectedRows= stmt.executeUpdate(query);

         if(affectedRows>0){
             System.out.println("Inseertion successfull affectedRows "+ affectedRows);
         }else {
             System.out.println("insertion failed");
         }


       }catch (SQLException e){
           System.out.println(e.getMessage());
       }



    }
}
