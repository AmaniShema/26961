package _26961.q6;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private String issueDate;

    public Payslip(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, String startDate, String endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, String issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary);

        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }
    public void generatePayslip() {
        System.out.println("26961");
        System.out.println("================================");
        System.out.println(" FINAL PAYSLIP (COMPUTED)");
        System.out.println("==================================");

        super.displayInfo();

        System.out.println("\n=================================");
        System.out.println("         **PAYSLIP SUMMARY**");
        System.out.println("====================================");
        System.out.println("Payslip No: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("--------------------------------------------");

        System.out.println("1. EARNINGS:");
        System.out.println("   Basic Pay:            " + String.format("%.2f", getBasicPay()));
        System.out.println("   Transport Allowance:  " + String.format("%.2f", getTransportAllowance()));
        System.out.println("   Housing Allowance:    " + String.format("%.2f", getHousingAllowance()));
        System.out.println("   Overtime/Bonus:       " + String.format("%.2f", getOvertimeAmount() + getBonus()));
        System.out.println("--------------------------------------------");
        System.out.println("   **GROSS SALARY:** " + String.format("%.2f", getGrossSalary()));
        System.out.println("--------------------------------------------");

        System.out.println("2. DEDUCTIONS:");
        System.out.println("   **RSSB Contribution (5%):** " + String.format("%.2f", getRssbContribution()));
        System.out.println("   PAYE Tax:             " + String.format("%.2f", getPayeTax()));
        System.out.println("   Loan Repayment:       " + String.format("%.2f", getLoanDeduction()));
        System.out.println("   Total Deductions:     " + String.format("%.2f", getTotalDeductions()));
        System.out.println("============================================");
        System.out.println("   **NET SALARY (Take-Home):** " + String.format("%.2f", getNetSalary()));
        System.out.println("============================================");
    }
}
