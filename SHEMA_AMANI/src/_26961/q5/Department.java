package _26961.q5;


public class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String createdDate, String updatedDate, String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        setDepartmentName(departmentName); // Validation via setter
        setDepartmentHead(departmentHead); // Validation via setter
    }
    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Department name cannot be empty.");
        }
        this.departmentName = departmentName;
    }

    public void setDepartmentHead(String departmentHead) {
        if (departmentHead == null || departmentHead.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Department head cannot be empty.");
        }
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("\n--- Department Info ---");
        System.out.println("Department: " + departmentName);
        System.out.println("Head: " + departmentHead);
    }
}
