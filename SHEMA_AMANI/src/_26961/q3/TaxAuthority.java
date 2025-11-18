package _26961.q3;


public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String createdDate, String updatedDate, String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        this.authorityName = authorityName;
        this.region = region;
        setEmail(email);
    }

    public void setEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (email == null || !email.matches(emailRegex)) {
            throw new IllegalArgumentException("Validation Error: TaxAuthority email is invalid.");
        }
        this.email = email;
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public String getRegion() {
        return region;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Tax Authority Info ---");
        System.out.println("Name: " + authorityName);
        System.out.println("Region: " + region);
        System.out.println("Email: " + email);
    }
}
