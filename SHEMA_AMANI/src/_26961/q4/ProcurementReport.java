package _26961.q4;


public final class ProcurementReport extends Invoice {
    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, String orderDate, double totalAmount,
                             String deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
    }

    public double calculateTotal() {
        return getInvoiceAmount();
    }

    @Override
    public void displayInfo() {
        System.out.println("26961");
        System.out.println("=============================================");
        System.out.println("PROCUREMENT REPORT (FINAL CLASS)");
        System.out.println("=============================================");

        super.displayInfo();

        double totalPurchase = calculateTotal();

        System.out.println("--- Procurement Report Summary ---");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Report Summary: " + summary);
        System.out.println("---------------------------------------------");
        System.out.println("**TOTAL PURCHASE VALUE (Calculated): " + String.format("%.2f", totalPurchase) + "**");
        System.out.println("---------------------------------------------");
    }
}