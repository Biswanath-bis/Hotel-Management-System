package CRUDOPERATION;

import java.sql.*;
public class RetriveDataByJdbc {
    public static void main(String[] args)  {

        String url="jdbc:mysql://localhost:3306/mydatabase";
        String user="root";
        String password ="Maa#@12";
        String query="SELECT * FROM Employees";

        try {
            //load all drivers
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Drivers loadded succesfully");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }


        try (Connection con = DriverManager.getConnection(url, user, password)){
            System.out.println("connected to database !");
            Statement stmt = con.createStatement();
            ResultSet res =stmt.executeQuery(query);

            while(res.next()){
                int id= res.getInt("id");
                String Name = res.getString("Name");
                String job_title = res.getString("job_title");
                double salary =  res.getDouble("salary");

                System.out.println();
                System.out.println("id :"+id);
                System.out.println("Name :"+Name);
                System.out.println("job_title :"+job_title);
                System.out.println("salary :"+salary);
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
}