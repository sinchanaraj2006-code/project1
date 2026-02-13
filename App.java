import java.sql.*;

public class App {
    public static void main(String[] args) {

        try {
            // Load MySQL Driver (optional in newer Java but safe)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect ONLY to existing DB
            String url = "jdbc:mysql://localhost:3306/company_db";
            String user = "root";
            String password = "PASSWORD";

            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}