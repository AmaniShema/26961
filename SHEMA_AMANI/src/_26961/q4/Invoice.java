package _26961.q4;

public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, String orderDate, double totalAmount,
                   String deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks);
        this.invoiceNo = invoiceNo;
        setInvoiceAmount(invoiceAmount);
    }

    public void setInvoiceAmount(double invoiceAmount) {
        if (invoiceAmount <= 0) {
            throw new IllegalArgumentException("Validation Error: Invoice amount must be greater than 0.");
        }
        this.invoiceAmount = invoiceAmount;
    }

    public double getInvoiceAmount() {
        return invoiceAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Invoice Info ---");
        System.out.println("Invoice Number: " + invoiceNo);
        System.out.println("Invoice Amount: $" + String.format("%.2f", invoiceAmount));
    }
}
