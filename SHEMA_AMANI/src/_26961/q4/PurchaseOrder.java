package _26961.q4;


public class PurchaseOrder extends Product {
    private String poNumber;
    private String orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, String orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        setTotalAmount(totalAmount);
    }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Validation Error: Total amount must be greater than 0.");
        }
        this.totalAmount = totalAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Purchase Order Info ---");
        System.out.println("PO Number: " + poNumber);
        System.out.println("Order Date: " + orderDate);
        System.out.println("Total Amount (Estimated): $" + String.format("%.2f", totalAmount));
    }
}
