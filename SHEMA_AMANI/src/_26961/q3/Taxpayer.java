package _26961.q3;


public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        this.address = address;
        setTin(tin);
        setTaxpayerName(taxpayerName);
    }

    public void setTin(String tin) {
        if (tin == null || !tin.matches("\\d{9}")) {
            throw new IllegalArgumentException("Validation Error: TIN must be exactly 9 digits.");
        }
        this.tin = tin;
    }

    public void setTaxpayerName(String taxpayerName) {
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Taxpayer name cannot be empty.");
        }
        this.taxpayerName = taxpayerName;
    }

    public String getTin() {
        return tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Taxpayer Info ---");
        System.out.println("TIN: " + tin);
        System.out.println("Name: " + taxpayerName);
        System.out.println("Address: " + address);
    }
}
