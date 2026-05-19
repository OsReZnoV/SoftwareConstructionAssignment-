import java.time.LocalDate;

public class HelloMediTrack {
    public static void main(String[] args) {
        System.out.println("MediTrack Patient System - v0.1");
        System.out.println("Developer: [YOUR FULL NAME]");
        System.out.println("Student ID: [YOUR STUDENT ID]");
        System.out.println("Status: Environment configured successfully.");
        String name = "Osama";
        LocalDate today = LocalDate.now();
        System.out.println("Welcome to MediTrack, " + name + ". Today is " + today + ".");
    }
}
