import java.sql.*;

public class Main {
    public static void main(String[] args) {
        //
//        Class.forName("com.mysql.cj.jdbc.Driver");

        // Connection
        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "root";
        String password = "shiba2004";
        String query = "insert into studentInfo (id, s_name, s_age, s_city) values (3, 'Rahul', 22, 'Delhi')";

        try (Connection connection = DriverManager.getConnection(url, user, password);) {
            Statement statement = connection.createStatement();

            int rowAffected = statement.executeUpdate(query);

            if(rowAffected == 0) {
                System.out.println("No rows affected");
            } else {
                System.out.println("Rows affected: " + rowAffected);
            }
            statement.close();
            connection.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}