import java.sql.*;

public class Transaction_JDBC {
    public static void main(String[] args) {
         String url="jdbc:mysql://localhost:3306/mydatabase";
         String user="root";
         String password ="Maa#@12";
         String withdrawQuery= "UPDATE accounts SET balance=balance-? WHERE accounts_number=?";
         String depositQuery= "UPDATE accounts SET balance=balance+? WHERE accounts_number=?";

         try {
             Class.forName("com.mysql.jdbc.Driver");
             System.out.println("All drivers are loaded");
         }catch (ClassNotFoundException e){
             System.out.println(e.getMessage());
         }

         try{
             Connection con = DriverManager.getConnection(url,user,password);
             System.out.println("connected to database");
             con.setAutoCommit(false);
             try {
                 PreparedStatement withdrawStatement = con.prepareStatement(withdrawQuery);
                 PreparedStatement depositStatement = con.prepareStatement(depositQuery);
                 withdrawStatement.setDouble(1, 500);
                 withdrawStatement.setString(2, "account123");
                 depositStatement.setDouble(1, 500);
                 depositStatement.setString(2, "account456");
                 int rowsAffectedWithdraw=  withdrawStatement.executeUpdate();
                 int rowsAffectedDeposit= depositStatement.executeUpdate();
                 if(rowsAffectedDeposit>0 && rowsAffectedWithdraw>0){
                     con.commit();
                     System.out.println("Transaction successfull");
                 }else{
                     con.rollback();
                     System.out.println("Transaction Failed");
                 }

             }catch(SQLException e){
                 System.out.println(e.getMessage());
             }


         }catch(SQLException e){
             System.out.println(e.getMessage());
         }

    }
}
