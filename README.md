# FitTrack

FitTrack is a Java program for logging workouts and keeping track of exercise progress.

## The Problem

When working out regularly, it can be hard to remember how much weight you lifted or how many reps you completed in previous sessions. I wanted a way to save that information so I could look back at older workouts and see how my performance has changed.

FitTrack lets users record their workouts and keeps that information saved between sessions.

## How It Works

When the program starts, it displays a menu with five options:

1. **Log Workout:** Enter an exercise, sets, reps, and weight. The current date is recorded automatically.
2. **View Workout History:** See all previously saved workouts.
3. **Track Progress:** Look at previous entries for a specific exercise and find the highest weight recorded.
4. **View Personal Records:** See the highest weight recorded for each exercise.
5. **Exit:** Close the program.

All workout information is saved in `data/workouts.csv`. When FitTrack starts, it reads the file and loads the previous workouts. New entries are added to the file so they are still there the next time the program runs.

## Tech Stack

- **Language:** Java
- **Libraries:** Scanner, ArrayList, File, FileWriter, IOException, LocalDate
- **Tools:** Visual Studio Code, Git, GitHub
- **Storage:** CSV file
- **Interface:** Command-line menu

## Project Structure

```text
Workout-Tracker/
├── src/
│   ├── Main.java
│   ├── Workout.java
│   └── WorkoutManager.java
├── data/
│   └── workouts.csv
├── docs/
│   └── system-diagram.png
├── .gitignore
└── README.md
```

## How to Run

### Requirements

- Java Development Kit (JDK) 25 or a compatible version.
- Git.

### Setup Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/ahaan-chhab/Workout-Tracker.git
   ```

2. Open the project folder:

   ```bash
   cd Workout-Tracker
   ```

3. Compile the Java files:

   ```bash
   javac src/*.java
   ```

4. Start the program:

   ```bash
   java -cp src Main
   ```

The FitTrack menu should now appear in the terminal.

## Example

### Logging a Workout

```text
Welcome to FitTrack!

===== FITTRACK =====
1. Log Workout
2. View Workout History
3. Track Progress
4. View Personal Records
5. Exit

Choose an option: 1

--- Log Exercise ---
Exercise name: Bench Press
Number of sets: 3
Reps per set: 10
Weight (lbs): 135
Workout saved!

Add another exercise? (yes/no): no
```

### Viewing Personal Records

If Bench Press has been recorded at both 135 and 145 pounds, the personal records menu will show:

```text
===== PERSONAL RECORDS =====
Bench Press: 145.0 lbs
```

## Roadmap

### Completed

- [x] Set up the command-line menu.
- [x] Allow users to log exercises, sets, reps, and weights.
- [x] Record the date of each workout.
- [x] Save workouts to a CSV file.
- [x] Load saved workouts when the program starts.
- [x] Display workout history.
- [x] Track progress for individual exercises.
- [x] Display personal records.

### Future Improvements

- [ ] Add graphs to show changes in exercise performance.
- [ ] Allow users to create their own workout routines.

## Demo

[Watch the FitTrack Video Walkthrough](https://youtu.be/MGbMDc_w4hE?si=0m2Mlyd3eaZwhuAF)
