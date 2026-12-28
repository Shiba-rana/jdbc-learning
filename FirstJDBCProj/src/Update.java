import java.sql.*;
import java.util.Scanner;

public class Update {
    public void updateStudents(Connection connection) throws SQLException {
        String sql = "update studentInfo set s_age = ? where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter student ID:");
            int studentId = sc.nextInt();
            statement.setInt(2, studentId);

            System.out.println("Enter new age:");
            int newAge = sc.nextInt();
            statement.setInt(1, newAge);

            int rowAffected = statement.executeUpdate();
            if (rowAffected == 0) {
                System.out.println("Update failed");
            } else {
                System.out.println("Update successful");
            }
        }
    }
}
