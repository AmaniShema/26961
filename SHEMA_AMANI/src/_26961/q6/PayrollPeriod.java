package _26961.q6;


public class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private String startDate;
    private String endDate;

    public PayrollPeriod(int id, String createdDate, String updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, String startDate, String endDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered);

        setMonth(month);
        setYear(year);
        setStartDate(startDate);
        setEndDate(endDate);
    }

    public void setMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Validation Error: Month must be between 1 and 12.");
        }
        this.month = month;
    }

    public void setYear(int year) {
        if (year < 2000) {
            throw new IllegalArgumentException("Validation Error: Year must be 2000 or greater.");
        }
        this.year = year;
    }

    public void setStartDate(String startDate) {
        if (startDate == null || startDate.isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Start date cannot be empty.");
        }
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        if (endDate == null || endDate.isEmpty()) {
            throw new IllegalArgumentException("Validation Error: End date cannot be empty.");
        }
        this.endDate = endDate;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("--- Payroll Period ---");
        System.out.println("Period: " + month + "/" + year);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
    }
}
