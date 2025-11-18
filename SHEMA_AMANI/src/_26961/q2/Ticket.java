package _26961.q2;

public final class Ticket extends Payment {
    private String ticketNumber;
    private String issueDate;

    private static final double TAX_RATE = 0.10; // 10% tax
    private static final double DISCOUNT = 50.00; // $50 flat discount

    public Ticket(int id, String createdDate, String updatedDate, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  String bookingDate, String seatNumber, String travelClass,
                  String paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, String issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);

        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }
    public double calculateFare() {
        double base = getBaseFare();
        double taxes = base * TAX_RATE;
        double finalFare = base + taxes - DISCOUNT;
        return Math.max(0, finalFare);
    }
    public String getTicketNumber() { return ticketNumber; }

    @Override
    public void displayInfo() {
        System.out.println("26961");
        System.out.println("====================================");
        System.out.println("TICKET INFORMATION (FINAL CLASS)");
        System.out.println("====================================");
        super.displayInfo();

        System.out.println("--- Ticket & Payment Details ---");
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Issue Date: " + issueDate);
        double totalFare = calculateFare();
        System.out.println("Base Fare: $" + String.format("%.2f", getBaseFare()));
        System.out.println("Taxes (" + String.format("%.0f%%", TAX_RATE * 100) + "): " + String.format("%.2f", getBaseFare() * TAX_RATE));
        System.out.println("Discount: " + String.format("%.2f", DISCOUNT));
        System.out.println("------------------------------------");
        System.out.println("TOTAL FARE DUE: " + String.format("%.2f", totalFare));
        System.out.println("Amount Paid: " + String.format("%.2f", getAmountPaid()));
    }
}
