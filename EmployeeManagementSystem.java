import java.sql.*;
import java.util.*;

// Single File Employee Management System
public class EmployeeManagementSystem {

    // ===== Database Config =====
    static final String URL = "jdbc:mysql://localhost:3306/company_db?createDatabaseIfNotExists=true";
    static final String USER = "root";
    static final String PASSWORD = "PASSWORD";

    // ===== Employee Model =====
    static class Employee {
        int id;
        String name;
        String email;
        String department;
        double salary;

        Employee() {}

        Employee(String name, String email, String department, double salary) {
            this.name = name;
            this.email = email;
            this.department = department;
            this.salary = salary;
        }
    }

    // ===== DB Connection =====
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // ===== Add Employee =====
    public static void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees(name,email,department,salary) VALUES (?,?,?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.name);
            ps.setString(2, emp.email);
            ps.setString(3, emp.department);
            ps.setDouble(4, emp.salary);

            ps.executeUpdate();
            System.out.println("✅ Employee Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== View All Employees =====
    public static void viewAllEmployees() {
        String sql = "SELECT * FROM employees";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID | Name | Email | Dept | Salary");
            System.out.println("-------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("department") + " | " +
                        rs.getDouble("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Update Employee =====
    public static void updateEmployee(int id, String dept, double salary) {
        String sql = "UPDATE employees SET department=?, salary=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dept);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✏️ Updated Successfully!" : "❌ Employee Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Delete Employee =====
    public static void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "🗑 Deleted Successfully!" : "❌ Employee Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Search Employee =====
    public static void searchEmployee(int id) {
        String sql = "SELECT * FROM employees WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nEmployee Found:");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Dept: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
            } else {
                System.out.println("❌ Employee Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Main Menu =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    System.out.print("Department: ");
                    String dept = sc.next();
                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    addEmployee(new Employee(name, email, dept, salary));
                    break;

                case 2:
                    viewAllEmployees();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    System.out.print("New Department: ");
                    String newDept = sc.next();
                    System.out.print("New Salary: ");
                    double newSal = sc.nextDouble();
                    updateEmployee(uid, newDept, newSal);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    deleteEmployee(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    searchEmployee(sc.nextInt());
                    break;

                case 6:
                    System.out.println("👋 Exiting...");
                    System.exit(0);
            }
        }
    }
}


