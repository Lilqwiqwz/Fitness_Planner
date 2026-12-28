# Fitness Planner

A Java console application for planning workouts and practicing object-oriented programming.

**Author:** Mukhamedin Abzal  
**Group:** ST2602  
**Language:** Java 21

## Assignment 2

The application demonstrates the main object-oriented programming requirements using a fitness planner:

- **Data abstraction and encapsulation:** `WorkoutRoutine` keeps its common data private and immutable. `WorkoutPool` keeps its collection private and returns read-only copies; `User` also protects its routine list.
- **Inheritance and polymorphism:** `StrengthWorkout` and `CardioWorkout` extend the abstract `WorkoutRoutine`. The pool stores base-class references, while overridden methods provide each workout's type and text representation.
- **Organized data pool:** `WorkoutPool` manages workout objects and provides type filtering, case-insensitive name search, and sorting by duration or name.
- **Object methods:** the workout classes override `toString()`, `equals()`, and `hashCode()`. Equality includes both the shared workout data and the specialized data.

## Project structure

```text
Fitness Planner/
├── src/
│   ├── FitnessApp.java       # Entry point and examples of pool operations
│   ├── User.java             # User and their workout routines
│   ├── WorkoutRoutine.java   # Abstract base class
│   ├── StrengthWorkout.java  # Strength workout specialization
│   ├── CardioWorkout.java    # Cardio workout specialization
│   └── WorkoutPool.java      # Encapsulated workout collection
├── .gitignore
└── README.md
```

## Compile and run

From the project root, using a JDK:

```powershell
javac -d out src\*.java
java -cp out FitnessApp
```

The same commands work in a terminal that uses `/` as its path separator by replacing `src\*.java` with `src/*.java`.

## Try the examples

Running `FitnessApp` displays users and their workouts, compares equal and unequal workout objects, lists the pool, filters by workout type, searches workout names, and sorts workouts by duration. `WorkoutPool` also includes a `sortByName()` operation for callers to try.
