package _26961.q4;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        this.orgName = orgName;
        this.address = address;
        setContactEmail(contactEmail); // Validation via setter
    }

    public void setContactEmail(String contactEmail) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (contactEmail == null || !contactEmail.matches(emailRegex)) {
            throw new IllegalArgumentException("Validation Error: Organization contact email is invalid.");
        }
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Organization Info ---");
        System.out.println("Name: " + orgName);
        System.out.println("Address: " + address);
        System.out.println("Email: " + contactEmail);
    }
}
