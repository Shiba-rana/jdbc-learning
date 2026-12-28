import java.sql.*;
import java.util.Scanner;

public class Insert {
    public void insertStudents(Connection connection) throws SQLException {
        String sql = "INSERT INTO studentInfo (id, s_name, s_age, s_city) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter student ID:");
            Integer id = sc.nextInt();
            statement.setInt(1, id);


            System.out.println("Enter student name:");
            String name = sc.next();
            statement.setString(2, name);


            System.out.println("Enter student age:");
            int age = sc.nextInt();
            statement.setInt(3, age);


            System.out.println("Enter student city:");
            String city = sc.next();
            statement.setString(4, city);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted == 0) {
                System.out.println("Insert failed");
            } else {
                System.out.println("Insert successful");
            }
        }
    }
}