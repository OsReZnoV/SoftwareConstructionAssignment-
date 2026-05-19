public class PatientRoster {
    public static void main(String[] args) {
        // 1. Stores an array of 5 Patient objects
        Patient[] roster = new Patient[5];

        roster[0] = new Patient("Maria Santos", 45, 38.9, "O+", true);
        roster[1] = new Patient("Ahmad Razali", 72, 37.1, "A-", false);
        roster[2] = new Patient("Osama", 21, 36.8, "B+", false);
        roster[3] = new Patient("John Doe", 30, 39.8, "AB+", true);
        roster[4] = new Patient("Jane Smith", 28, 37.4, "O-", true);

        // 2. Iterates over the array using a for loop and calls printSummary()
        System.out.println("=== Displaying Full Patient Roster ===");
        for (int i = 0; i < roster.length; i++) {
            roster[i].printSummary();
            System.out.println(); // Blank line for readable separation
        }

        // 3. Finds and prints the patient with the highest temperature
        Patient highestTempPatient = roster[0];
        for (int i = 1; i < roster.length; i++) {
            if (roster[i].temperatureC > highestTempPatient.temperatureC) {
                highestTempPatient = roster[i];
            }
        }
        System.out.println("=== Patient with Highest Temperature ===");
        highestTempPatient.printSummary();
        System.out.println();

        // 4. Counts and prints how many patients are classified as HIGH risk
        int highRiskCount = 0;
        for (int i = 0; i < roster.length; i++) {
            if (roster[i].assessRisk().equals("HIGH")) {
                highRiskCount++;
            }
        }
        System.out.println("=== Risk Assessment Summary ===");
        System.out.println("Total HIGH risk patients: " + highRiskCount);
    }
}