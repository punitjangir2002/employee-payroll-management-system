import java.util.List;
import java.util.Scanner;

/**
 * ════════════════════════════════════════════════════════════════
 *   EMPLOYEE PAYROLL SYSTEM — Main.java
 *   Console-based menu-driven entry point.
 *
 *   Author  : [Your Name]
 *   College : [Your College Name]
 *   Subject : Core Java & DBMS Project
 * ════════════════════════════════════════════════════════════════
 */
public class Main {

    // Shared scanner — one Scanner for the whole program
    private static final Scanner sc  = new Scanner(System.in);
    private static final EmployeeDAO dao = new EmployeeDAO();

    // ── Entry Point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {

        printWelcome();

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("  Enter your choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> showTotalPayroll();
                case 7 -> {
                    System.out.println("\n  Thank you for using Payroll System. Goodbye!\n");
                    running = false;
                }
                default -> System.out.println("\n  [!] Invalid choice. Please enter 1-7.\n");
            }
        }

        sc.close();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 1 — ADD EMPLOYEE
    // ══════════════════════════════════════════════════════════════════════════
    private static void addEmployee() {
        printSectionHeader("ADD NEW EMPLOYEE");

        System.out.println("  Employee Type:");
        System.out.println("    1. Full-time (fixed monthly salary)");
        System.out.println("    2. Part-time (hourly rate × hours worked)");
        int typeChoice = readInt("  Select type (1 or 2): ");

        if (typeChoice != 1 && typeChoice != 2) {
            System.out.println("\n  [!] Invalid type selected.\n");
            return;
        }

        String name = readString("  Enter employee name: ");
        if (name.isEmpty()) {
            System.out.println("\n  [!] Name cannot be empty.\n");
            return;
        }

        Employee emp;

        if (typeChoice == 1) {
            // ── Full-time ──
            double salary = readPositiveDouble("  Enter monthly salary (₹): ");
            emp = new FullTimeEmployee(0, name, salary);
            emp.calculateTax(); // also calls calculateSalary() internally

        } else {
            // ── Part-time ──
            double rate  = readPositiveDouble("  Enter hourly rate (₹): ");
            int    hours = readPositiveInt    ("  Enter hours worked this month: ");
            emp = new PartTimeEmployee(0, name, rate, hours);
            emp.calculateTax();
        }

        // Display calculated values before saving
        System.out.printf("%n  %-20s : ₹ %.2f%n", "Gross Salary",  emp.getSalary());
        System.out.printf(  "  %-20s : ₹ %.2f%n", "Tax Deduction", emp.getTax());
        System.out.printf(  "  %-20s : ₹ %.2f%n", "Net Salary",    emp.getNetSalary());

        boolean saved = dao.addEmployee(emp);
        if (saved) {
            System.out.println("\n  ✔  Employee added successfully!\n");
        } else {
            System.out.println("\n  ✘  Failed to add employee. Check DB connection.\n");
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 2 — VIEW ALL EMPLOYEES
    // ══════════════════════════════════════════════════════════════════════════
    private static void viewAllEmployees() {
        printSectionHeader("ALL EMPLOYEES");

        List<Employee> list = dao.getAllEmployees();

        if (list.isEmpty()) {
            System.out.println("  No employees found in the database.\n");
            return;
        }

        printTableHeader();
        for (Employee emp : list) {
            System.out.println(emp); // calls Employee.toString()
        }
        printTableFooter();
        System.out.printf("  Total records: %d%n%n", list.size());
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 3 — SEARCH EMPLOYEE BY ID
    // ══════════════════════════════════════════════════════════════════════════
    private static void searchEmployee() {
        printSectionHeader("SEARCH EMPLOYEE");

        int id = readPositiveInt("  Enter Employee ID to search: ");
        Employee emp = dao.getEmployeeById(id);

        if (emp == null) {
            System.out.printf("%n  [!] No employee found with ID = %d.%n%n", id);
        } else {
            printTableHeader();
            System.out.println(emp);
            printTableFooter();
            System.out.println();
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 4 — UPDATE EMPLOYEE
    // ══════════════════════════════════════════════════════════════════════════
    private static void updateEmployee() {
        printSectionHeader("UPDATE EMPLOYEE");

        int id = readPositiveInt("  Enter Employee ID to update: ");
        Employee existing = dao.getEmployeeById(id);

        if (existing == null) {
            System.out.printf("%n  [!] Employee with ID %d not found.%n%n", id);
            return;
        }

        System.out.printf("  Current Name : %s%n", existing.getName());
        System.out.printf("  Current Type : %s%n", existing.getType());
        System.out.printf("  Current Salary: ₹ %.2f%n%n", existing.getSalary());

        String newName = readString("  Enter new name (press Enter to keep current): ");
        if (!newName.isEmpty()) {
            existing.setName(newName);
        }

        System.out.println("  Update salary?  1=Yes  2=No");
        int sal = readInt("  Choice: ");

        if (sal == 1) {
            if ("Full-time".equals(existing.getType())) {
                double newSalary = readPositiveDouble("  Enter new monthly salary (₹): ");
                FullTimeEmployee fte = new FullTimeEmployee(id, existing.getName(), newSalary);
                fte.calculateTax();
                existing.setSalary   (fte.getSalary());
                existing.setTax      (fte.getTax());
                existing.setNetSalary(fte.getNetSalary());
            } else {
                double rate  = readPositiveDouble("  Enter new hourly rate (₹): ");
                int    hours = readPositiveInt    ("  Enter hours worked this month: ");
                PartTimeEmployee pte = new PartTimeEmployee(id, existing.getName(), rate, hours);
                pte.calculateTax();
                existing.setSalary   (pte.getSalary());
                existing.setTax      (pte.getTax());
                existing.setNetSalary(pte.getNetSalary());
            }
        }

        boolean updated = dao.updateEmployee(existing);
        if (updated) {
            System.out.println("\n  ✔  Employee updated successfully!\n");
        } else {
            System.out.println("\n  ✘  Update failed. Check DB connection.\n");
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 5 — DELETE EMPLOYEE
    // ══════════════════════════════════════════════════════════════════════════
    private static void deleteEmployee() {
        printSectionHeader("DELETE EMPLOYEE");

        int id = readPositiveInt("  Enter Employee ID to delete: ");
        Employee existing = dao.getEmployeeById(id);

        if (existing == null) {
            System.out.printf("%n  [!] Employee with ID %d not found.%n%n", id);
            return;
        }

        System.out.printf("  Found: %s (%s)%n", existing.getName(), existing.getType());
        System.out.print("  Are you sure you want to delete? (yes/no): ");
        String confirm = sc.nextLine().trim().toLowerCase();

        if ("yes".equals(confirm)) {
            boolean deleted = dao.deleteEmployee(id);
            if (deleted) {
                System.out.println("\n  ✔  Employee deleted successfully!\n");
            } else {
                System.out.println("\n  ✘  Delete failed. Check DB connection.\n");
            }
        } else {
            System.out.println("\n  Delete cancelled.\n");
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MENU 6 — TOTAL PAYROLL
    // ══════════════════════════════════════════════════════════════════════════
    private static void showTotalPayroll() {
        printSectionHeader("TOTAL MONTHLY PAYROLL");

        double total = dao.getTotalPayroll();
        System.out.printf("  Total Net Payroll (all employees): ₹ %,.2f%n%n", total);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  UI HELPERS — print banners, menus, table borders
    // ══════════════════════════════════════════════════════════════════════════
    private static void printWelcome() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║       EMPLOYEE PAYROLL MANAGEMENT SYSTEM     ║");
        System.out.println("  ║          Core Java + MySQL (JDBC)            ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println("  ┌─────────────────────────────┐");
        System.out.println("  │         MAIN MENU           │");
        System.out.println("  ├─────────────────────────────┤");
        System.out.println("  │  1. Add Employee            │");
        System.out.println("  │  2. View All Employees      │");
        System.out.println("  │  3. Search Employee         │");
        System.out.println("  │  4. Update Employee         │");
        System.out.println("  │  5. Delete Employee         │");
        System.out.println("  │  6. Total Payroll           │");
        System.out.println("  │  7. Exit                    │");
        System.out.println("  └─────────────────────────────┘");
    }

    private static void printSectionHeader(String title) {
        System.out.println();
        System.out.println("  ── " + title + " " + "─".repeat(Math.max(0, 40 - title.length())));
    }

    private static void printTableHeader() {
        System.out.println();
        System.out.println("  ┌──────┬──────────────────────┬────────────┬────────────┬──────────┬──────────────┐");
        System.out.println("  │  ID  │ Name                 │ Type       │ Salary (₹) │ Tax (₹)  │ Net Pay (₹)  │");
        System.out.println("  ├──────┼──────────────────────┼────────────┼────────────┼──────────┼──────────────┤");
    }

    private static void printTableFooter() {
        System.out.println("  └──────┴──────────────────────┴────────────┴────────────┴──────────┴──────────────┘");
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  INPUT HELPERS — read and validate user input
    // ══════════════════════════════════════════════════════════════════════════

    /** Reads an integer; re-prompts on bad input. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid whole number.");
            }
        }
    }

    /** Reads a positive integer (> 0); re-prompts on bad/negative input. */
    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("  [!] Value must be greater than zero.");
        }
    }

    /** Reads a positive double (> 0.0); re-prompts on bad/negative input. */
    private static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value > 0) return value;
                System.out.println("  [!] Value must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number (e.g. 45000.00).");
            }
        }
    }

    /** Reads a trimmed string (allows empty for "keep current" prompts). */
    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
