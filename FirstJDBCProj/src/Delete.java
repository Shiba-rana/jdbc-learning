import java.sql.*;
import java.util.Scanner;

public class Delete {
    public void deleteStudents(Connection connection) throws SQLException {
        String sql = "delete from studentInfo where id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter student ID:");
            Integer id = sc.nextInt();
            statement.setInt(1, id);

            int rowAffected = statement.executeUpdate();
            if (rowAffected == 0) {
                System.out.println("Delete failed");
            } else {
                System.out.println("Delete successful");
            }
        }
    }
}
