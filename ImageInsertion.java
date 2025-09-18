//import java.io.FileInputStream;
//import java.io.IOException;
//import java.sql.*;
//
//public class ImageInsertion {
//
//    static String url="jdbc:mysql://localhost:3306/mydatabase";
//    static String user="root";
//    static String password ="Maa#@12";
//    String query="Insert into";
//    public static void main(String[] args) {
//        try{
//            Class.forName("com.mysql.jdbc.Driver");
//        }catch(ClassNotFoundException e){
//            System.out.println(e.getMessage());
//        }
//
//        try{
//              Connection con=DriverManager.getConnection(url,user,password);
//            FileInputStream fileInputStream = new FileInputStream(image_path);
//            byte[] imageData= new byte[fileInputStream.available()];
//            fileInputStream.read(imageData);
//
//            PreparedStatement preparedStatement = con.prepareStatement(query);
//            preparedStatement.setBytes(1,imageData);
//            int aaffected =preparedStatement.executeUpdate();
//
//        }catch(SQLException e){
//            System.out.println(e.getMessage()  );
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//
//}
