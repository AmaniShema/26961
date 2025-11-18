package _26961.q6;


public class SalaryStructure extends PayrollPeriod {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                           String deptName, String deptCode, String managerName,
                           int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                           int month, int year, String startDate, String endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate);

        setBasicPay(basicPay);
        setTransportAllowance(transportAllowance);
        setHousingAllowance(housingAllowance);
    }

    public void setBasicPay(double basicPay) {
        if (basicPay < 0) {
            throw new IllegalArgumentException("Validation Error: Basic Pay cannot be negative.");
        }
        this.basicPay = basicPay;
    }

    public void setTransportAllowance(double transportAllowance) {
        if (transportAllowance < 0) {
            throw new IllegalArgumentException("Validation Error: Transport Allowance cannot be negative.");
        }
        this.transportAllowance = transportAllowance;
    }

    public void setHousingAllowance(double housingAllowance) {
        if (housingAllowance < 0) {
            throw new IllegalArgumentException("Validation Error: Housing Allowance cannot be negative.");
        }
        this.housingAllowance = housingAllowance;
    }

    public double getBasicPay() {
        return basicPay;
    }
    public double getTransportAllowance() {
        return transportAllowance;
    }
    public double getHousingAllowance() {
        return housingAllowance;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Salary Structure ---");
        System.out.println("Basic Pay: " + String.format("%.2f", basicPay));
        System.out.println("Transport Allowance: " + String.format("%.2f", transportAllowance));
        System.out.println("Housing Allowance: " + String.format("%.2f", housingAllowance));
    }
}
