package _26961.q3;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        this.categoryName = categoryName;
        setRate(rate);
        setCode(code);
    }

    public void setRate(double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException("Validation Error: Tax rate must be greater than 0.");
        }
        this.rate = rate;
    }
    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("Validation Error: Category code must be at least 3 characters long.");
        }
        this.code = code;
    }

    public double getRate() {
        return rate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Tax Category Info ---");
        System.out.println("Category: " + categoryName);
        System.out.println("Code: " + code);
        System.out.println("Rate: " + String.format("%.2f%%", rate * 100));
    }
}