/**
 * FullTimeEmployee.java
 * Represents a salaried, full-time employee.
 *
 * OOP Concepts:
 *   - Inheritance : extends Employee (reuses id, name, type, etc.)
 *   - Polymorphism: overrides calculateSalary() and calculateTax()
 *                   with full-time-specific logic.
 */
public class FullTimeEmployee extends Employee {

    // Extra field specific to full-time employees
    private double monthlySalary; // fixed monthly gross pay

    // ── Constructor ───────────────────────────────────────────────────────────
    public FullTimeEmployee(int id, String name, double monthlySalary) {
        super(id, name, "Full-time"); // call parent constructor
        this.monthlySalary = monthlySalary;
    }

    // ── Overridden Methods ────────────────────────────────────────────────────

    /**
     * Full-time salary = fixed monthly salary (already set).
     * No calculation needed — just return the stored value.
     */
    @Override
    public double calculateSalary() {
        setSalary(monthlySalary);   // store in parent field
        return monthlySalary;
    }

    /**
     * Tax slab logic (simple, beginner-friendly):
     *   Salary <= 20,000  → 0 % tax
     *   Salary <= 50,000  → 5 % tax
     *   Salary <= 100,000 → 10% tax
     *   Salary >  100,000 → 20% tax
     */
    @Override
    public double calculateTax() {
        double gross = calculateSalary();
        double tax;

        if (gross <= 20_000) {
            tax = 0.0;
        } else if (gross <= 50_000) {
            tax = gross * 0.05;
        } else if (gross <= 100_000) {
            tax = gross * 0.10;
        } else {
            tax = gross * 0.20;
        }

        setTax(tax);
        setNetSalary(calculateNetSalary()); // parent helper
        return tax;
    }

    // ── Getter / Setter ───────────────────────────────────────────────────────
    public double getMonthlySalary()                     { return monthlySalary; }
    public void   setMonthlySalary(double monthlySalary) { this.monthlySalary = monthlySalary; }
}
