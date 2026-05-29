/**
 * PartTimeEmployee.java
 * Represents a part-time / hourly employee.
 *
 * OOP Concepts:
 *   - Inheritance : extends Employee
 *   - Polymorphism: different salary and tax logic from FullTimeEmployee
 */
public class PartTimeEmployee extends Employee {

    private double hourlyRate;  // pay per hour worked
    private int    hoursWorked; // total hours worked this month

    // ── Constructor ───────────────────────────────────────────────────────────
    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name, "Part-time");
        this.hourlyRate   = hourlyRate;
        this.hoursWorked  = hoursWorked;
    }

    // ── Overridden Methods ────────────────────────────────────────────────────

    /**
     * Part-time salary = hourly rate × hours worked this month.
     */
    @Override
    public double calculateSalary() {
        double gross = hourlyRate * hoursWorked;
        setSalary(gross);
        return gross;
    }

    /**
     * Flat 10% tax for part-time employees (simple and fair).
     */
    @Override
    public double calculateTax() {
        double gross = calculateSalary();
        double tax   = gross * 0.10;

        setTax(tax);
        setNetSalary(calculateNetSalary());
        return tax;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public double getHourlyRate()                  { return hourlyRate; }
    public void   setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    public int  getHoursWorked()                 { return hoursWorked; }
    public void setHoursWorked(int hoursWorked)  { this.hoursWorked = hoursWorked; }
}
