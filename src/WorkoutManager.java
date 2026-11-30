import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WorkoutManager {

    private ArrayList<Workout> workouts = new ArrayList<>();
    private String fileName = "data/workouts.csv";

    public WorkoutManager() {
        loadWorkouts();
    }

    public void addWorkout(Workout workout) {
        workouts.add(workout);
        saveWorkouts();
    }

    public void showHistory() {
        System.out.println("\n===== WORKOUT HISTORY =====");

        if (workouts.isEmpty()) {
            System.out.println("No workouts recorded yet.");
            return;
        }

        for (Workout workout : workouts) {
            System.out.println(workout);
        }
    }

    public void showProgress(Scanner input) {
        System.out.print("Enter exercise name: ");
        String exercise = input.nextLine();

        boolean found = false;
        double highestWeight = 0;

        System.out.println("\n===== PROGRESS: " + exercise + " =====");

        for (Workout workout : workouts) {

            // Ignore capitalization so users do not need to type the exercise name exactly.
            if (workout.getExercise().equalsIgnoreCase(exercise)) {
                System.out.println(workout);

                if (workout.getWeight() > highestWeight) {
                    highestWeight = workout.getWeight();
                }

                found = true;
            }
        }

        if (!found) {
            System.out.println("No records found for this exercise.");
        } else {
            System.out.println("Personal Record: " + highestWeight + " lbs");
        }
    }

    public void showPersonalRecords() {
        System.out.println("\n===== PERSONAL RECORDS =====");

        if (workouts.isEmpty()) {
            System.out.println("No workouts recorded yet.");
            return;
        }

        for (int i = 0; i < workouts.size(); i++) {

            Workout current = workouts.get(i);
            String exercise = current.getExercise();

            boolean alreadyDisplayed = false;

            // Check earlier entries so each exercise only appears once.
            for (int j = 0; j < i; j++) {
                if (workouts.get(j).getExercise()
                        .equalsIgnoreCase(exercise)) {
                    alreadyDisplayed = true;
                }
            }

            if (!alreadyDisplayed) {

                double highestWeight = 0;

                // Compare all entries for this exercise to find its highest recorded weight.
                for (Workout workout : workouts) {
                    if (workout.getExercise()
                            .equalsIgnoreCase(exercise)) {

                        if (workout.getWeight() > highestWeight) {
                            highestWeight = workout.getWeight();
                        }
                    }
                }

                System.out.println(exercise + ": "
                        + highestWeight + " lbs");
            }
        }
    }

    public void loadWorkouts() {
        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try {
            Scanner fileInput = new Scanner(file);

            while (fileInput.hasNextLine()) {
                String line = fileInput.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    try {
                        Workout workout = new Workout(
                                parts[0],
                                parts[1],
                                Integer.parseInt(parts[2]),
                                Integer.parseInt(parts[3]),
                                Double.parseDouble(parts[4])
                        );

                        workouts.add(workout);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid workout entry.");
                    }
                }
            }

            fileInput.close();

        } catch (IOException e) {
            System.out.println("Error loading workout history.");
        }
    }

    public void saveWorkouts() {
        File folder = new File("data");

        // Create the data folder if it does not exist, such as after a fresh clone.
        if (!folder.exists()) {
            folder.mkdirs();
        }

        try {
            // Rewrite the file with the full list so all previous workouts stay saved.
            FileWriter writer = new FileWriter(fileName);

            for (Workout workout : workouts) {
                writer.write(
                        workout.getDate() + ","
                        + workout.getExercise() + ","
                        + workout.getSets() + ","
                        + workout.getReps() + ","
                        + workout.getWeight() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving workouts.");
        }
    }
}
