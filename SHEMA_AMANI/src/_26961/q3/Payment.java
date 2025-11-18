package _26961.q3;

public class Payment extends TaxAssessment {
    private String paymentDate;
    private double paymentAmount;

    public Payment(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   String assessmentDate, double assessedTax,
                   String paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax);
        this.paymentDate = paymentDate;
        setPaymentAmount(paymentAmount);
    }

    public void setPaymentAmount(double paymentAmount) {
        if (paymentAmount <= 0) {
            throw new IllegalArgumentException("Validation Error: Payment amount must be greater than 0.");
        }
        this.paymentAmount = paymentAmount;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Payment Info ---");
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Amount: $" + String.format("%.2f", paymentAmount));
    }
}
