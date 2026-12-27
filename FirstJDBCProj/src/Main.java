import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        // load and register the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // the connection
        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "root";
        String password = "shiba2004";
        Connection connect = DriverManager.getConnection(url, user, password);

        // create statement
        Statement statement = connect.createStatement();

        // execute query
        String sql = "insert into studentInfo (id, s_name, s_age, s_city) values (2, 'SR', 22, 'Odisha')";
        int rowAffected = statement.executeUpdate(sql);

        // process the query
        if(rowAffected == 0) {
            System.out.println("Insert failed");
        } else {
            System.out.println("Insert successful");
        }

        // close the resources
        statement.close();
        connect.close();
    }
}