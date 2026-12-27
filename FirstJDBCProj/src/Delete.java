import java.sql.*;

public class Delete {
    public void deleteStudents(Connection connection) throws SQLException {
        String sql = "delete from studentInfo where id = 2";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            int rowAffected = statement.executeUpdate();
            if (rowAffected == 0) {
                System.out.println("Insert failed");
            } else {
                System.out.println("Insert successful");
            }
        }
    }
}
