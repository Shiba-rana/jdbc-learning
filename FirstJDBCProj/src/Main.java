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

        // INSERT QUERY
//        String sql = "insert into studentInfo (id, s_name, s_age, s_city) values (2, 'SR', 22, 'Odisha')";

        // UPDATE QUERY
//        String sql = " update studentInfo set s_age = 23 where id = 2";

        // RETRIEVE DATA
//        String sql = "select * from studentInfo";

        // DELETE DATA
        String sql = "delete from studentInfo where id = 2";

//        int rowAffected = statement.executeUpdate(sql);

        int rowAffected = statement.executeUpdate(sql);

        // process the result
//        while(rs.next()) {
//            System.out.println(
//                    "\nId: " + rs.getInt(1) + " " +
//                            "\nS_Name: " + rs.getString(2) + ", " +
//                            "S_Age: " + rs.getInt(3) + ", " +
//                            "S_City: " + rs.getString(4)
//            );
//        }

        // process the query
        if(rowAffected == 0) {
            System.out.println("Insert failed");
        } else {
            System.out.println("Insert successful");
        }

        // close the resources
//        rs.close();
        statement.close();
        connect.close();
    }
}