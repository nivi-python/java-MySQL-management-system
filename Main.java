import java.sql.*;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- EMPLOYEE MANAGEMENT (JDBC) ---");
            System.out.println("1. View All");
            System.out.println("2. Add Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());
            try {
                if (ch == 1) viewAll();
                else if (ch == 2) addEmployee();
                else if (ch == 3) updateSalary();
                else if (ch == 4) deleteEmployee();
                else if (ch == 5) break;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // READ - SELECT
    static void viewAll() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("role") + " | Rs." + rs.getDouble("salary"));
        }
        con.close();
    }

    // CREATE - PreparedStatement (Safe)
    static void addEmployee() throws Exception {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Role: "); String role = sc.nextLine();
        System.out.print("Salary: "); double sal = Double.parseDouble(sc.nextLine());

        Connection con = DBConnection.getConnection();
        // Transaction start
        con.setAutoCommit(false);
        String sql = "INSERT INTO employees (name, role, salary) VALUES (?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, role);
        ps.setDouble(3, sal);
        ps.executeUpdate();
        con.commit(); // Transaction success
        System.out.println("Employee Added!");
        con.close();
    }

    // UPDATE
    static void updateSalary() throws Exception {
        System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("New Salary: "); double sal = Double.parseDouble(sc.nextLine());
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE employees SET salary=? WHERE id=?");
        ps.setDouble(1, sal); ps.setInt(2, id);
        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Updated!" : "ID not found!");
        con.close();
    }

    // DELETE
    static void deleteEmployee() throws Exception {
        System.out.print("ID to Delete: "); int id = Integer.parseInt(sc.nextLine());
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM employees WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Deleted!");
        con.close();
    }
}
