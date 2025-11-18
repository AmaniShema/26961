package _26961.q6;


public class Employee extends Department {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String deptName, String deptCode, String managerName,
                    int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);
        this.fullName = fullName;
        this.position = position;

        setEmployeeID(employeeID);
        setBaseSalary(baseSalary);
        setRssbRegistered(rssbRegistered);
    }

    public void setEmployeeID(int employeeID) {
        if (employeeID < 1000) {
            throw new IllegalArgumentException("Validation Error: Employee ID must be 1000 or greater.");
        }
        this.employeeID = employeeID;
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("Validation Error: Base salary must be greater than 0.");
        }
        this.baseSalary = baseSalary;
    }

    public void setRssbRegistered(boolean rssbRegistered) {
        this.rssbRegistered = rssbRegistered;
    }

    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Employee Info ---");
        System.out.println("ID: " + employeeID);
        System.out.println("Name: " + fullName);
        System.out.println("Position: " + position);
        System.out.println("Base Salary: $" + String.format("%.2f", baseSalary));
        System.out.println("RSSB Registered: " + (rssbRegistered ? "Yes" : "No"));
    }
}
