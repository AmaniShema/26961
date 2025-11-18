package _26961.q4;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);
        this.supplierName = supplierName;
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }

    public void setSupplierTIN(String supplierTIN) {
        if (supplierTIN == null || !supplierTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Validation Error: Supplier TIN must be exactly 9 digits.");
        }
        this.supplierTIN = supplierTIN;
    }

    public void setContact(String contact) {
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new IllegalArgumentException("Validation Error: Supplier contact phone must be exactly 10 digits.");
        }
        this.contact = contact;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierTIN() {
        return supplierTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Supplier Info ---");
        System.out.println("Name: " + supplierName);
        System.out.println("TIN: " + supplierTIN);
        System.out.println("Contact Phone: " + contact);
    }
}
