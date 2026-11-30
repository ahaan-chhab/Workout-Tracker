# FitTrack

## Project Goal

FitTrack is a Java workout tracker. It lets users record exercises, sets, reps, and weights. Users can also view their workout history and see their strength progress.

## Problem

Keeping track of workouts can be difficult without a place to store previous exercises and weights. FitTrack makes it easier to record workouts and compare performance over time.

## How It Works

Users choose an option from the main menu to log a workout, view their history, track progress, or view personal records. Workout information is saved in a CSV file so it is still available when the program is reopened.

## Tech Stack

- **Language:** Java
- **Libraries:** Scanner, ArrayList, File, FileWriter, LocalDate
- **Tools:** Git, GitHub, and VS Code
- **Storage:** CSV file
- **Interface:** Command-line menu

## Project Structure

- `src/` - Java source code.
- `data/` - Saved workout information.
- `docs/` - Project diagrams and planning documents.
- `tests/` - Testing notes and test cases.

## How to Run

1. Clone this repository.
2. Open the project folder in VS Code.
3. Make sure Java is installed.
4. Open a terminal in the project folder.
5. Run:

```bash
javac src/*.java
java -cp src Main
```

## Example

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
```

## Roadmap

- [x] Create the command-line menu.
- [x] Log exercises, sets, reps, and weights.
- [x] Save workout history to a file.
- [x] View previous workouts.
- [x] Track exercise progress.
- [x] Track personal records.
- [ ] Add progress graphs.
- [ ] Create custom workout routines.

## Demo

Add your project demonstration video link here.