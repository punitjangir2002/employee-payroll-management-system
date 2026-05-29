/**
 * Employee.java
 * Abstract base class representing a generic employee.
 * 
 * OOP Concepts Used:
 *   - Abstraction: This class cannot be instantiated directly.
 *     It defines the blueprint that all employee types must follow.
 *   - Encapsulation: All fields are private, accessed via getters/setters.
 */
public abstract class Employee {

    // ── Fields ────────────────────────────────────────────────────────────────
    private int    id;
    private String name;
    private String type;       // "Full-time" or "Part-time"
    private double salary;     // gross salary (before tax)
    private double tax;        // tax amount
    private double netSalary;  // salary after tax

    // ── Constructor ───────────────────────────────────────────────────────────
    public Employee(int id, String name, String type) {
        this.id   = id;
        this.name = name;
        this.type = type;
    }

    // ── Abstract Methods ──────────────────────────────────────────────────────
    /**
     * Each subclass MUST provide its own salary-calculation logic.
     * This is the Polymorphism hook — same method name, different behaviour.
     */
    public abstract double calculateSalary();

    /**
     * Each subclass MUST provide its own tax-calculation logic.
     */
    public abstract double calculateTax();

    // ── Concrete Helper ───────────────────────────────────────────────────────
    /**
     * Computes net salary = gross salary - tax.
     * Called after calculateSalary() and calculateTax() have been called.
     */
    public double calculateNetSalary() {
        return this.salary - this.tax;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public int    getId()           { return id; }
    public void   setId(int id)     { this.id = id; }

    public String getName()              { return name; }
    public void   setName(String name)   { this.name = name; }

    public String getType()              { return type; }
    public void   setType(String type)   { this.type = type; }

    public double getSalary()                { return salary; }
    public void   setSalary(double salary)   { this.salary = salary; }

    public double getTax()               { return tax; }
    public void   setTax(double tax)     { this.tax = tax; }

    public double getNetSalary()                   { return netSalary; }
    public void   setNetSalary(double netSalary)   { this.netSalary = netSalary; }

    // ── Display ───────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "| %-4d | %-20s | %-10s | %10.2f | %8.2f | %12.2f |",
            id, name, type, salary, tax, netSalary
        );
    }
}
