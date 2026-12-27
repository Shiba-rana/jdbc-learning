import java.sql.*;

public class Insert {
    public void insertStudents(Connection connection) throws SQLException {
        String sql = "INSERT INTO studentInfo (id, s_name, s_age, s_city) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, 2);
            statement.setString(2, "Raja");
            statement.setInt(3, 24);
            statement.setString(4, "Pune");

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted == 0) {
                System.out.println("Insert failed");
            } else {
                System.out.println("Insert successful");
            }
        }
    }
}