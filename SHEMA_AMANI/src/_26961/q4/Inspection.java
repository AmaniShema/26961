package _26961.q4;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, String orderDate, double totalAmount,
                      String deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        this.inspectorName = inspectorName;
        this.remarks = remarks;
        setStatus(status);
    }

    public void setStatus(String status) {
        String normalizedStatus = status != null ? status.trim().toLowerCase() : "";
        if (normalizedStatus.equals("passed") || normalizedStatus.equals("failed")) {
            this.status = status;
        } else {
            throw new IllegalArgumentException("Validation Error: Status must be 'Passed' or 'Failed'.");
        }
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Inspection Info ---");
        System.out.println("Inspector: " + inspectorName);
        System.out.println("Status: " + status);
        System.out.println("Remarks: " + remarks);
    }
}
