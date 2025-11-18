package _26961.q2;

public class Booking extends Passenger {
    private String bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, String createdDate, String updatedDate, String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   String bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact);

        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;

        setTravelClass(travelClass);
    }

    public void setTravelClass(String travelClass) {
        String normalizedClass = travelClass != null ? travelClass.trim().toLowerCase() : "";

        if (normalizedClass.equals("economy") || normalizedClass.equals("business") || normalizedClass.equals("first")) {
            this.travelClass = travelClass;
        } else {
            throw new IllegalArgumentException("Travel class must be 'Economy', 'Business', or 'First'.");
        }
    }

    public String getTravelClass() {
        return travelClass;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
    @Override
    public void displayInfo() {
        System.out.println("--- Booking Info ---");
        super.displayInfo();
        System.out.println("Booking Date : " + bookingDate);
        System.out.println("Travel Class: " + travelClass);
        System.out.println("Seat Number: " + seatNumber);
    }
}
