package _26961.q6;


public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        this.orgName = orgName;
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(contactEmail);
    }

    public void setRssbNumber(String rssbNumber) {
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) {
            throw new IllegalArgumentException("Validation Error: RSSB Number must be exactly 8 digits.");
        }
        this.rssbNumber = rssbNumber;
    }

    public void setContactEmail(String contactEmail) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (contactEmail == null || !contactEmail.matches(emailRegex)) {
            throw new IllegalArgumentException("Validation Error: Contact email is invalid.");
        }
        this.contactEmail = contactEmail;
    }

    public void setOrgCode(String orgCode) {
        if (orgCode == null || orgCode.length() < 3) {
            throw new IllegalArgumentException("Validation Error: Organization code must be at least 3 characters long.");
        }
        this.orgCode = orgCode;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Organization Info ---");
        System.out.println("Name: " + orgName);
        System.out.println("Code: " + orgCode);
        System.out.println("RSSB Number: " + rssbNumber);
        System.out.println("Email: " + contactEmail);
    }
}
