package _26961.q6;


public class Allowance extends Deduction {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, String startDate, String endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double payeTax, double loanDeduction,
                     double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                payeTax, loanDeduction);

        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
        setBonus(bonus);
    }

    public void setOvertimeHours(double overtimeHours) {
        if (overtimeHours < 0) {
            throw new IllegalArgumentException("Validation Error: Overtime hours cannot be negative.");
        }
        this.overtimeHours = overtimeHours;
    }

    public void setOvertimeRate(double overtimeRate) {
        if (overtimeRate < 0) {
            throw new IllegalArgumentException("Validation Error: Overtime rate cannot be negative.");
        }
        this.overtimeRate = overtimeRate;
    }

    public void setBonus(double bonus) {
        if (bonus < 0) {
            throw new IllegalArgumentException("Validation Error: Bonus cannot be negative.");
        }
        this.bonus = bonus;
    }

    public double getOvertimeAmount() {
        return overtimeHours * overtimeRate;
    }
    public double getBonus() {
        return bonus;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        double otAmount = getOvertimeAmount();

        System.out.println("\n--- Allowances ---");
        System.out.println("Overtime Hours: " + String.format("%.1f", overtimeHours));
        System.out.println("Overtime Rate: $" + String.format("%.2f", overtimeRate));
        System.out.println("Overtime Amount: $" + String.format("%.2f", otAmount));
        System.out.println("Bonus: $" + String.format("%.2f", bonus));
    }
}