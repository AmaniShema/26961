package _26961.q2;

    public class Airport extends Entity {
        private String airportName;
        private String code;
        private String location;

        public Airport(int id, String createdDate, String updatedDate, String airportName, String code, String location) {
            super(id, createdDate, updatedDate); // Calls Entity constructor
            this.airportName = airportName;
            this.location = location;

            setCode(code);
        }

        public void setCode(String code) {
            if (code != null && code.matches("[A-Z]{3}")) {
                this.code = code;
            } else {
                throw new IllegalArgumentException("Airport code must be exactly 3 uppercase letters (e.g., 'JFK').");
            }
        }

        public String getAirportName() { return airportName; }
        public String getCode() {
            return code;
        }
        public String getLocation() {
            return location;
        }

        @Override
        public void displayInfo() {
            System.out.println("--- Airport Info ---");
            super.displayInfo();
            System.out.println("Name: " + airportName);
            System.out.println("Code: " + code);
            System.out.println("Location: " + location);
        }
    }
