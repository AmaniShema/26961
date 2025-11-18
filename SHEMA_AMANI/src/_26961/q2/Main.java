package _26961.q2;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=====================");
        System.out.println("Flight Booking System");
        System.out.println("======================");

        int chainId = 3001;
        String currentDate = "2025-11-18";

        System.out.println("--- Airport Details ---");
        System.out.print("Airport Name: ");
        String airportName = sc.nextLine();

        System.out.print("Airport Code (3 uppercase letters): ");
        String airportCode = sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        System.out.println("--- Airline Details ---");
        System.out.print("Airline Name: ");
        String airlineName = sc.nextLine();

        System.out.print("Airline Code (2-4 letters): ");
        String airlineCode = sc.nextLine();

        System.out.print("Contact Email: ");
        String contactEmail = sc.nextLine();

        System.out.println("--- Flight Details ---");
        System.out.print("Flight Number: ");
        String flightNumber = sc.nextLine();

        System.out.print("Departure (Code): ");
        String departure = sc.nextLine();

        System.out.print("Destination (Code): ");
        String destination = sc.nextLine();

        System.out.print("Base Fare (>0): ");
        double baseFare = parseDoubleSafe(sc.nextLine(), 1.0);

        System.out.println("--- Pilot & Crew Details ---");
        System.out.print("Pilot Name: ");
        String pilotName = sc.nextLine();

        System.out.print("License Number (Not empty): ");
        String licenseNumber = sc.nextLine();

        System.out.print("Experience Years (>=2): ");
        int experienceYears = parseIntSafe(sc.nextLine(), 2);

        System.out.print("Crew Name: ");
        String crewName = sc.nextLine();

        System.out.print("Role (Not empty): ");
        String role = sc.nextLine();

        System.out.print("Shift (Day/Night): ");
        String shift = sc.nextLine();

        System.out.println("--- Passenger & Booking Details ---");
        System.out.print("Passenger Name: ");
        String passengerName = sc.nextLine();

        System.out.print("Age (>0): ");
        int age = parseIntSafe(sc.nextLine(), 1);

        System.out.print("Gender (Male/Female/Other): ");
        String gender = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        System.out.print("Booking Date: ");
        String bookingDate = sc.nextLine();

        System.out.print("Seat Number: ");
        String seatNumber = sc.nextLine();

        System.out.print("Travel Class (Economy/Business/First): ");
        String travelClass = sc.nextLine();

        System.out.println("--- Payment & Ticket Details ---");
        System.out.print("Payment Date: ");
        String paymentDate = sc.nextLine();

        System.out.print("Payment Method (Not empty): ");
        String paymentMethod = sc.nextLine();

        System.out.print("Amount Paid (>0): $");
        double amountPaid = parseDoubleSafe(sc.nextLine(), baseFare * 1.10);

        System.out.print("Ticket Number: ");
        String ticketNumber = sc.nextLine();

        System.out.print("Ticket Issue Date: ");
        String issueDate = sc.nextLine();

        try {
            System.out.println("Attempting to create Final Ticket object...");
            Ticket finalTicket = new Ticket(
                    chainId, currentDate, currentDate,
                    airportName, airportCode, location,
                    airlineName, airlineCode, contactEmail,
                    flightNumber, departure, destination, baseFare,
                    pilotName, licenseNumber, experienceYears,
                    crewName, role, shift,
                    passengerName, age, gender, contact,
                    bookingDate, seatNumber, travelClass,
                    paymentDate, paymentMethod, amountPaid,
                    ticketNumber, issueDate
            );
            finalTicket.displayInfo();

        } catch (IllegalArgumentException e) {
            System.err.println("ERROR: Object creation failed due to validation: " + e.getMessage());
            System.err.println("Please check your input data against the required validation rules.");
        } finally {
            sc.close();
        }
    }

    private static int parseIntSafe(String s, int fallback) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    private static double parseDoubleSafe(String s, double fallback) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }
}