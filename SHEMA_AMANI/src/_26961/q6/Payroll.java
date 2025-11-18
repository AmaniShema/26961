package _26961.q6;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);

        this.grossSalary = calculateGrossSalary();
        this.totalDeductions = getTotalDeductions();
        this.netSalary = calculateNetSalary();
    }

    private double calculateGrossSalary() {
        return getBasicPay() + getTransportAllowance() + getHousingAllowance() + getOvertimeAmount() + getBonus();
    }

    private double calculateNetSalary() {
        return calculateGrossSalary() - getTotalDeductions();
    }

    public double getGrossSalary() {
        return grossSalary;
    }
    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Payroll Summary ---");
        System.out.println("Gross Salary (Basic + All Allowances): $" + String.format("%.2f", grossSalary));
        System.out.println("Total Deductions: $" + String.format("%.2f", totalDeductions));
        System.out.println("Net Salary (Gross - Deductions): $" + String.format("%.2f", netSalary));
    }
}
