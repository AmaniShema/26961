package _26961.q3;


public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;
    private static final double TAX_CREDITS = 200.00;

    public TaxRecord(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     String assessmentDate, double assessedTax,
                     String paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = computeTax();
    }
    public double computeTax() {
        double salary = getSalary();
        double rate = getTaxRate();

        double grossTax = salary * rate;
        double payableTax = grossTax - TAX_CREDITS;

        return Math.max(0, payableTax);
    }

    @Override
    public void displayInfo() {
        System.out.println("26961");
        System.out.println("====================================");
        System.out.println(" TAX RECORD (FINAL CLASS) ");
        System.out.println("====================================");

        super.displayInfo();

        double payableTax = computeTax();

        System.out.println("--- Tax Record Summary ---");
        System.out.println("Receipt Number: " + receiptNo);
        System.out.println("Computed Gross Tax (Salary x Rate): " + String.format("%.2f", getSalary() * getTaxRate()));
        System.out.println("Tax Credits Applied: -" + String.format("%.2f", TAX_CREDITS));
        System.out.println("------------------------------------");
        System.out.println("**TOTAL PAYABLE TAX: " + String.format("%.2f", payableTax) + "**");
        System.out.println("Payment Amount Received: $" + String.format("%.2f", getPaymentAmount()));
    }
}
