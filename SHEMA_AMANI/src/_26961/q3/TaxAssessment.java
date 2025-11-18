package _26961.q3;

public class TaxAssessment extends TaxDeclaration {
    private String assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         String assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        this.assessmentDate = assessmentDate;
        setAssessedTax(assessedTax);
    }

    public void setAssessedTax(double assessedTax) {
        if (assessedTax < 0) {
            throw new IllegalArgumentException("Validation Error: Assessed tax amount cannot be negative.");
        }
        this.assessedTax = assessedTax;
    }

    public String getAssessmentDate() {
        return assessmentDate;
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Tax Assessment Info ---");
        System.out.println("Assessment Date: " + assessmentDate);
        System.out.println("Assessed Tax Amount: $" + String.format("%.2f", assessedTax));
    }
}
