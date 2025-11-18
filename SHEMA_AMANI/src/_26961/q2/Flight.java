package _26961.q2;


public class Flight extends Airline {
    private String flightNumber;
    private String departure; // Keeping these as Strings now since the Airport object is the superclass
    private String destination;
    private double baseFare;

    public Flight(int id, String createdDate, String updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail);

        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight number cannot be empty.");
        }

        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        setBaseFare(baseFare);
    }

    public void setBaseFare(double baseFare) {
        if (baseFare > 0) {
            this.baseFare = baseFare;
        } else {
            throw new IllegalArgumentException("Base fare must be greater than 0.");
        }
    }

    // Getters
    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }

    @Override
    public void displayInfo() {
        System.out.println("--- Flight Info ---");
        super.displayInfo();
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Departure: " + departure);
        System.out.println("Destination: " + destination);
        System.out.println("Base Fare: $" + String.format("%.2f", baseFare));
    }
}
