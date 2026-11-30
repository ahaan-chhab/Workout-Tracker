
import java.util.Scanner;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        WorkoutManager manager = new WorkoutManager();

        boolean running = true;

        System.out.println("Welcome to FitTrack!");

        while (running) {

            System.out.println("\n===== FITTRACK =====");
            System.out.println("1. Log Workout");
            System.out.println("2. View Workout History");
            System.out.println("3. Track Progress");
            System.out.println("4. View Personal Records");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {

                boolean anotherExercise = true;

                while (anotherExercise) {

                    System.out.println("\n--- Log Exercise ---");

                    System.out.print("Exercise name: ");
                    String exercise = input.nextLine().trim();

                    // Commas are not allowed because they are used to separate values in the CSV file.
                    while (exercise.isEmpty() || exercise.contains(",")) {
                        System.out.println("Enter a valid exercise name without commas.");
                        System.out.print("Exercise name: ");
                        exercise = input.nextLine().trim();
                    }

                    int sets = getPositiveInt(input, "Number of sets: ");
                    int reps = getPositiveInt(input, "Reps per set: ");
                    double weight = getNonNegativeDouble(input, "Weight (lbs): ");

                    // The date is generated automatically so users do not have to enter it themselves.
                    String date = LocalDate.now().toString();

                    Workout workout = new Workout(
                            date, exercise, sets, reps, weight
                    );

                    manager.addWorkout(workout);

                    System.out.println("Workout saved!");

                    System.out.print("Add another exercise? (yes/no): ");
                    String answer = input.nextLine();

                    anotherExercise = answer.equalsIgnoreCase("yes");
                }

            } else if (choice.equals("2")) {

                manager.showHistory();

            } else if (choice.equals("3")) {

                manager.showProgress(input);

            } else if (choice.equals("4")) {

                manager.showPersonalRecords();

            } else if (choice.equals("5")) {

                running = false;
                System.out.println("Thanks for using FitTrack!");

            } else {

                System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }

    public static int getPositiveInt(Scanner input, String message) {

        while (true) {
            System.out.print(message);

            try {
                int number = Integer.parseInt(input.nextLine());

                if (number > 0) {
                    return number;
                }

                System.out.println("Please enter a number greater than zero.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    public static double getNonNegativeDouble(Scanner input, String message) {

        while (true) {
            System.out.print(message);

            try {
                double number = Double.parseDouble(input.nextLine());

                if (Double.isFinite(number) && number >= 0) {
                    return number;
                }

                System.out.println("Please enter a non-negative weight.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
