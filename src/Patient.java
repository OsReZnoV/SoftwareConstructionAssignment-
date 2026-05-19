public class Patient {

    // Fields — data belonging to each Patient object
    String name;
    int    age;
    double temperatureC;
    String bloodType;
    boolean isAdmitted; // New field added

    // Constructor — updated to initialize the new admission status
    public Patient(String name, int age, double temperatureC, String bloodType, boolean isAdmitted) {
        this.name         = name;
        this.age          = age;
        this.temperatureC = temperatureC;
        this.bloodType    = bloodType;
        this.isAdmitted   = isAdmitted;
    }

    // New Method — assesses risk level based on temperature thresholds
    public String assessRisk() {
        if (this.temperatureC >= 39.5) {
            return "HIGH";
        } else if (this.temperatureC >= 37.5) {
            return "MODERATE";
        } else {
            return "LOW";
        }
    }

    // Method — updated to display risk level and admission status
    public void printSummary() {
        System.out.println("--- Patient Summary ---");
        System.out.println("Name:        " + this.name);
        System.out.println("Age:         " + this.age);
        System.out.println("Temp:        " + this.temperatureC + "°C");
        System.out.println("Blood:       " + this.bloodType);
        System.out.println("Risk Level:  " + this.assessRisk()); // Prints evaluated risk level
        System.out.println("Admitted:    " + (this.isAdmitted ? "Yes" : "No")); // Prints admission status
    }

    public static void main(String[] args) {
        // Initializing patient objects with the updated constructor [cite: 190]
        Patient p1 = new Patient("Maria Santos", 45, 38.9, "O+", true);
        Patient p2 = new Patient("Ahmad Razali", 72, 37.1, "A-", false);

        // Creating a third Patient object with custom fictional data
        Patient p3 = new Patient("Osama", 21, 36.8, "B+", false);

        // Printing summaries to verify implementation
        p1.printSummary();
        System.out.println();
        p2.printSummary();
        System.out.println();
        p3.printSummary(); // Call printSummary() for the custom patient
    }
}