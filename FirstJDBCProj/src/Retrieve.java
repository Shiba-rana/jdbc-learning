import java.sql.*;

public class Retrieve {
    public void showStudents(Connection connection) throws SQLException {
        String sql = "SELECT id, s_name, s_age, s_city FROM studentInfo";

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(sql)) {
            while (results.next()) {
                System.out.printf("%d | %s | %d | %s%n",
                        results.getInt("id"),
                        results.getString("s_name"),
                        results.getInt("s_age"),
                        results.getString("s_city"));
            }
        }
    }
}