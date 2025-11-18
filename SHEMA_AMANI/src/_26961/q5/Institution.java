package _26961.q5;

public class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, String createdDate, String updatedDate, String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        this.institutionName = institutionName;
        this.address = address;
        setCode(code);
    }
    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("Validation Error: Institution code must be at least 3 characters long.");
        }
        this.code = code;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public String getCode() {
        return code;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Institution Info ---");
        System.out.println("Name: " + institutionName);
        System.out.println("Code: " + code);
        System.out.println("Address: " + address);
    }
}