package _26961.q6;


public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
    }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Department name cannot be empty.");
        }
        this.deptName = deptName;
    }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3) {
            throw new IllegalArgumentException("Validation Error: Department code must be at least 3 characters long.");
        }
        this.deptCode = deptCode;
    }

    public void setManagerName(String managerName) {
        if (managerName == null || managerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Manager name cannot be empty.");
        }
        this.managerName = managerName;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public String getManagerName() {
        return managerName;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Department Info ---");
        System.out.println("Name: " + deptName);
        System.out.println("Code: " + deptCode);
        System.out.println("Manager: " + managerName);
    }
}
