package _26961.q3;

public class TaxDeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN);
        this.declarationMonth = declarationMonth;
        setTotalIncome(totalIncome);
    }

    public void setTotalIncome(double totalIncome) {
        if (totalIncome < 0) {
            throw new IllegalArgumentException("Validation Error: Total income cannot be negative.");
        }
        this.totalIncome = totalIncome;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Tax Declaration Info ---");
        System.out.println("Month: " + declarationMonth);
        System.out.println("Total Declared Income: $" + String.format("%.2f", totalIncome));
    }
}