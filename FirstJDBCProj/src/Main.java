import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        //
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "root";
        String password = "shiba2004";

        try (Connection connect = DriverManager.getConnection(url, user, password)) {
            // insert
            Insert insert = new Insert();
            insert.insertStudents(connect);

            // Retrieve
//            Retrieve retrieve = new Retrieve();
//            retrieve.showStudents(connect);
        }
    }
}
