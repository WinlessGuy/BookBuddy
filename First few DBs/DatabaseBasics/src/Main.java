import javax.swing.plaf.nimbus.State;
import java.sql.Connection;
import java.sql.*;


public class Main {
    public static void main(String[] args) {
        try{
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/books", "root", "1324");
            Statement statement = connection.createStatement();
            ResultSet resultset = statement.executeQuery("select * from `books for you`");

            System.out.println("Books ");
            while (resultset.next()) {

                System.out.println(resultset.getString("Book Name"));

            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}