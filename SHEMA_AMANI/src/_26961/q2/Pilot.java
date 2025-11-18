package _26961.q2;


public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, String createdDate, String updatedDate, String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare);

        this.pilotName = pilotName;
        setLicenseNumber(licenseNumber);
        setExperienceYears(experienceYears);
    }


    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Pilot license number cannot be empty.");
        }
        this.licenseNumber = licenseNumber;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 2) {
            throw new IllegalArgumentException("Pilot must have at least 2 years of experience.");
        }
        this.experienceYears = experienceYears;
    }

    public String getPilotName() {
        return pilotName;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public void displayInfo() {
        System.out.println("--- Pilot Info ---");
        super.displayInfo();
        System.out.println("Name: " + pilotName);
        System.out.println("Licence Number: " + licenseNumber);
        System.out.println("Year's of Experience: " + experienceYears);
    }
}
