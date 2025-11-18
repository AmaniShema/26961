package _26961.q6;


public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    private static final double RSSB_RATE = 0.05; // 5%

    public Deduction(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, String startDate, String endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance);

        this.rssbContribution = calculateRssbContribution();

        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }

    private double calculateRssbContribution() {
        if (isRssbRegistered()) {
            return getBasicPay() * RSSB_RATE;
        }
        return 0.0;
    }

    public void setPayeTax(double payeTax) {
        if (payeTax < 0) {
            throw new IllegalArgumentException("Validation Error: PAYE Tax cannot be negative.");
        }
        this.payeTax = payeTax;
    }

    public void setLoanDeduction(double loanDeduction) {
        if (loanDeduction < 0) {
            throw new IllegalArgumentException("Validation Error: Loan Deduction cannot be negative.");
        }
        this.loanDeduction = loanDeduction;
    }

    public double getRssbContribution() {
        return rssbContribution;
    }
    public double getPayeTax() {
        return payeTax;
    }
    public double getLoanDeduction() {
        return loanDeduction;
    }
    public double getTotalDeductions() {
        return rssbContribution + payeTax + loanDeduction;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Deductions ---");
        System.out.println("RSSB Contribution (5% of Basic Pay): $" + String.format("%.2f", rssbContribution));
        System.out.println("PAYE Tax: $" + String.format("%.2f", payeTax));
        System.out.println("Loan Deduction: $" + String.format("%.2f", loanDeduction));
        System.out.println("TOTAL DEDUCTIONS: $" + String.format("%.2f", getTotalDeductions()));
    }
}