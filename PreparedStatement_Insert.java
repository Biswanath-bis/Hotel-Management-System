import java.sql.*;
import java.util.Scanner;

public class PreparedStatement_Insert {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String user="root";
        String password ="Maa#@12";
        String query="insert into Employees(id,Name,job_title,salary) values(?,?,?,?)";

        try{
            Class.forName("com.mysql.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try(Connection con  = DriverManager.getConnection(url,user,password)){
            Scanner sc =new Scanner(System.in);
            PreparedStatement  preparedStatement = con.prepareStatement (query);
            preparedStatement.setInt(1,sc.nextInt());
            sc.nextLine();
            preparedStatement.setString(2,sc.nextLine());
            preparedStatement.setString(3,sc.nextLine());
            preparedStatement.setDouble(4,sc.nextDouble());
            int affectedRows= preparedStatement.executeUpdate();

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
