package _26961.q4;


public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact);
        this.productName = productName;
        setUnitPrice(unitPrice); // Validation via setter
        setQuantity(quantity);   // Validation via setter
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Validation Error: Unit price must be greater than 0.");
        }
        this.unitPrice = unitPrice;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Validation Error: Quantity must be non-negative.");
        }
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Product Info ---");
        System.out.println("Name: " + productName);
        System.out.println("Unit Price: $" + String.format("%.2f", unitPrice));
        System.out.println("Quantity: " + quantity);
    }
}
