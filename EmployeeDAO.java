import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeDAO.java  (DAO = Data Access Object)
 *
 * Centralises ALL database operations for the employees table.
 * The rest of the application never writes raw SQL — it just calls these methods.
 *
 * Techniques demonstrated:
 *   - PreparedStatement (prevents SQL Injection)
 *   - try-with-resources  (auto-closes Connection, Statement, ResultSet)
 *   - Proper exception handling with meaningful messages
 */
public class EmployeeDAO {

    // ──────────────────────────────────────────────────────────────────────────
    // 1. ADD EMPLOYEE  (INSERT)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Inserts a new employee record into the database.
     *
     * @param emp  Employee object (already has salary/tax/netSalary computed)
     * @return     true if insert was successful
     */
    public boolean addEmployee(Employee emp) {
        String sql = "INSERT INTO employees (name, type, salary, tax, net_salary) "
                   + "VALUES (?, ?, ?, ?, ?)";

        // try-with-resources: Connection and PreparedStatement close automatically
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getType());
            ps.setDouble(3, emp.getSalary());
            ps.setDouble(4, emp.getTax());
            ps.setDouble(5, emp.getNetSalary());

            int rows = ps.executeUpdate(); // returns number of rows affected
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not add employee: " + e.getMessage());
            return false;
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    // 2. VIEW ALL EMPLOYEES  (SELECT ALL)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Retrieves all employee records from the database.
     *
     * @return List of Employee objects (as base-class references)
     */
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = mapRowToEmployee(rs); // helper below
                list.add(emp);
            }

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not fetch employees: " + e.getMessage());
        }

        return list;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // 3. SEARCH BY ID  (SELECT with WHERE)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Finds a single employee by their primary key.
     *
     * @param id  The employee ID to look up
     * @return    Employee if found, null otherwise
     */
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRowToEmployee(rs);
            }

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not search employee: " + e.getMessage());
        }

        return null; // not found
    }

    // ──────────────────────────────────────────────────────────────────────────
    // 4. UPDATE EMPLOYEE  (UPDATE)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Updates an existing employee's details by ID.
     * All fields (name, type, salary, tax, net_salary) are updated at once.
     *
     * @param emp  Employee object with updated values; emp.getId() identifies the row
     * @return     true if update was successful
     */
    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE employees "
                   + "SET name=?, type=?, salary=?, tax=?, net_salary=? "
                   + "WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getType());
            ps.setDouble(3, emp.getSalary());
            ps.setDouble(4, emp.getTax());
            ps.setDouble(5, emp.getNetSalary());
            ps.setInt   (6, emp.getId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not update employee: " + e.getMessage());
            return false;
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    // 5. DELETE EMPLOYEE  (DELETE)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Deletes an employee record by ID.
     *
     * @param id  The employee ID to delete
     * @return    true if deletion was successful
     */
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not delete employee: " + e.getMessage());
            return false;
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    // 6. TOTAL PAYROLL  (Aggregate query — bonus feature)
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Returns the sum of all net salaries (total payroll cost for the month).
     */
    public double getTotalPayroll() {
        String sql = "SELECT SUM(net_salary) AS total FROM employees";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {
            System.out.println("  [DB ERROR] Could not calculate payroll: " + e.getMessage());
        }

        return 0.0;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // PRIVATE HELPER — map one ResultSet row → Employee object
    // ──────────────────────────────────────────────────────────────────────────
    /**
     * Reads the current row of a ResultSet and constructs an Employee.
     * Uses a dummy salary object so we can store DB values without recalculating.
     */
    private Employee mapRowToEmployee(ResultSet rs) throws SQLException {
        int    id        = rs.getInt   ("id");
        String name      = rs.getString("name");
        String type      = rs.getString("type");
        double salary    = rs.getDouble("salary");
        double tax       = rs.getDouble("tax");
        double netSalary = rs.getDouble("net_salary");

        // We use FullTimeEmployee as a "plain" carrier object here.
        // Salary/tax/netSalary come straight from DB, no recalculation needed.
        Employee emp;
        if ("Full-time".equals(type)) {
            emp = new FullTimeEmployee(id, name, salary);
        } else {
            // For display purposes hourlyRate=salary, hoursWorked=1
            emp = new PartTimeEmployee(id, name, salary, 1);
        }

        emp.setSalary   (salary);
        emp.setTax      (tax);
        emp.setNetSalary(netSalary);

        return emp;
    }
}
