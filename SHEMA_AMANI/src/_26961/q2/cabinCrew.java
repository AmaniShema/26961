package _26961.q2;

public class cabinCrew extends Pilot{
    private String crewName;
    private String role;
    private String shift;

    public cabinCrew(int id, String createdDate, String updatedDate, String airportName, String code, String location, String airlineName, String airlineCode, String contactEmail, String flightNumber, String departure, String destination, double baseFare, String pilotName, String licenseNumber, int experienceYears, String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, code, location, airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears);
        this.crewName = crewName;
        setRole(role);
        setShift(shift);
    }
    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Crew role cannot be empty.");
        }
        this.role = role;
    }
    public void setShift(String shift) {
        String normalizedShift = shift != null ? shift.trim().toLowerCase() : "";
        if (normalizedShift.equals("day") || normalizedShift.equals("night")) {
            this.shift = shift;
        } else {
            throw new IllegalArgumentException("Shift must be 'Day' or 'Night'.");
        }
    }

    public String getCrewName() {
        return crewName;
    }

    public String getRole() {
        return role;
    }

    public String getShift() {
        return shift;
    }
    public void displayInfo() {
        System.out.println("--- Cabin Crew Info ---");
        super.displayInfo();
        System.out.println("Name: " + crewName);
        System.out.println("Role: " + role);
        System.out.println("Shift: " + shift);
    }
}
