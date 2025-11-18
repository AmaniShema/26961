package _26961.q2;


public class Passenger extends cabinCrew {
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(int id, String createdDate, String updatedDate, String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift);

        this.passengerName = passengerName;
        this.contact = contact;
        setAge(age);
        setGender(gender);
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Passenger age must be greater than 0.");
        }
        this.age = age;
    }

    public void setGender(String gender) {
        String normalizedGender = gender != null ? gender.trim().toLowerCase() : "";
        if (normalizedGender.equals("male") || normalizedGender.equals("female") || normalizedGender.equals("other")) {
            this.gender = gender;
        } else {
            throw new IllegalArgumentException("Gender must be 'Male', 'Female', or 'Other'.");
        }
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContact() {
        return contact;
    }
    @Override
    public void displayInfo() {
        System.out.println("--- Passenger Info ---");
        super.displayInfo();
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Contact: " + contact);
    }
}
