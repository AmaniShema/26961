package _26961.q2;


public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, String createdDate, String updatedDate, String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        this.airlineName = airlineName;

        setAirlineCode(airlineCode);
        setContactEmail(contactEmail);
    }

    public void setAirlineCode(String airlineCode) {
        if (airlineCode != null && airlineCode.matches("[A-Za-z]{2,4}")) {
            this.airlineCode = airlineCode.toUpperCase();
        } else {
            throw new IllegalArgumentException("Airline code must be 2 to 4 letters.");
        }
    }

    public void setContactEmail(String contactEmail) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

        if (contactEmail != null && contactEmail.matches(emailRegex)) {
            this.contactEmail = contactEmail;
        } else {
            throw new IllegalArgumentException("Invalid contact email format.");
        }
    }

    public String getAirlineName() {
        return airlineName;
    }
    public String getAirlineCode() {
        return airlineCode;
    }
    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public void displayInfo() {
        System.out.println("--- Airline Info ---");
        super.displayInfo();
        System.out.println("Airline Name: " + airlineName);
        System.out.println("Airline Code: " + airlineCode);
        System.out.println("Contact Email: " + contactEmail);
    }
}
