import java.sql.*;

public class Update {
    public void updateStudents(Connection connection) throws SQLException {
        String sql = "update studentInfo set s_age = 23 where id = 1";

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
