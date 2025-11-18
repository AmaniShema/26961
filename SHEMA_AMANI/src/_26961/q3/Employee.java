package _26961.q3;


public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, String createdDate, String updatedDate, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact);
        this.employeeName = employeeName;
        setSalary(salary);
        setEmployeeTIN(employeeTIN);
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            throw new IllegalArgumentException("Validation Error: Employee salary must be greater than 0.");
        }
        this.salary = salary;
    }

    public void setEmployeeTIN(String employeeTIN) {
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Validation Error: Employee TIN must be exactly 9 digits.");
        }
        this.employeeTIN = employeeTIN;
    }

    public double getSalary() {
        return salary;
    }
    public double getTaxRate() {
        return getRate();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Employee Info ---");
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee TIN: " + employeeTIN);
        System.out.println("Salary: $" + String.format("%.2f", salary));
    }
}