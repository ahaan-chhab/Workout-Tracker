
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static ArrayList<String> workoutEntries = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean running = true;

        System.out.println("Welcome to FitTrack!");

        while (running) {
            System.out.println("\n===== FITTRACK =====");
            System.out.println("1. Log Workout");
            System.out.println("2. View Workout History");
            System.out.println("3. Track Progress");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            if (choice.equals("1")) {
                logWorkout(input);
            } else if (choice.equals("2")) {
                viewHistory();
            } else if (choice.equals("3")) {
                System.out.println("Progress tracking coming soon!");
            } else if (choice.equals("4")) {
                running = false;
                System.out.println("Thanks for using FitTrack!");
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }

    public static void logWorkout(Scanner input) {
        String anotherExercise = "yes";

        while (anotherExercise.equalsIgnoreCase("yes")) {
            System.out.println("\n--- Log Exercise ---");

            System.out.print("Exercise name: ");
            String exercise = input.nextLine();

            System.out.print("Number of sets: ");
            String sets = input.nextLine();

            System.out.print("Reps per set: ");
            String reps = input.nextLine();

            System.out.print("Weight (lbs): ");
            String weight = input.nextLine();

            String entry = exercise + " | " + sets + " sets | "
                    + reps + " reps | " + weight + " lbs";

            workoutEntries.add(entry);

            System.out.println("Exercise logged!");

            System.out.print("Add another exercise? (yes/no): ");
            anotherExercise = input.nextLine();
        }
    }

    public static void viewHistory() {
        System.out.println("\n--- Workout History ---");

        if (workoutEntries.isEmpty()) {
            System.out.println("No workouts logged yet.");
        } else {
            for (String entry : workoutEntries) {
                System.out.println(entry);
            }
        }
    }
}
