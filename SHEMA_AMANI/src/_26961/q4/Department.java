package _26961.q4;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, String createdDate, String updatedDate, String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        this.deptName = deptName;
        setDeptCode(deptCode);
    }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3 || !deptCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Validation Error: Department code must be alphanumeric and at least 3 characters long.");
        }
        this.deptCode = deptCode;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Department Info ---");
        System.out.println("Name: " + deptName);
        System.out.println("Code: " + deptCode);
    }
}