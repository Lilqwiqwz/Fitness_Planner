public class FitnessApp {
    public static void main(String[] args) {
        User alex = new User("Neymar", 20, "Get stronger");
        User sam = new User("Ronaldo", 22, "Build endurance");

        StrengthWorkout strengthWorkout =
                new StrengthWorkout("Full Body", 45, 3, 12);
        StrengthWorkout sameStrengthWorkout =
                new StrengthWorkout("Full Body", 45, 3, 12);
        CardioWorkout cardioWorkout =
                new CardioWorkout("Morning Run", 30, 5.0);
        CardioWorkout intervalWorkout =
                new CardioWorkout("Interval Run", 25, 3.5);

        alex.addRoutine(strengthWorkout);
        sam.addRoutine(cardioWorkout);

        WorkoutPool workoutPool = new WorkoutPool();
        workoutPool.addWorkout(strengthWorkout);
        workoutPool.addWorkout(cardioWorkout);
        workoutPool.addWorkout(intervalWorkout);

        System.out.println("=== Fitness Planner: Assignment 2 ===");
        printUserAndRoutines(alex);
        printUserAndRoutines(sam);

        System.out.println();
        System.out.println("Are the two strength workouts equal? "
                + strengthWorkout.equals(sameStrengthWorkout));
        System.out.println("Do equal strength workouts have matching hash codes? "
                + (strengthWorkout.hashCode() == sameStrengthWorkout.hashCode()));
        System.out.println("Are the strength and cardio workouts equal? "
                + strengthWorkout.equals(cardioWorkout));

        System.out.println();
        System.out.println("All workouts:");
        printWorkouts(workoutPool.getAllWorkouts());

        System.out.println();
        System.out.println("Cardio workouts:");
        printWorkouts(workoutPool.filterByType("cardio"));

        System.out.println();
        System.out.println("Search for 'run':");
        printWorkouts(workoutPool.searchByName("run"));

        System.out.println();
        System.out.println("Workouts sorted by duration:");
        printWorkouts(workoutPool.sortByDuration());
    }

    private static void printUserAndRoutines(User user) {
        System.out.println();
        System.out.println(user);
        for (WorkoutRoutine routine : user.getRoutines()) {
            System.out.println("  - " + routine);
        }
    }

    private static void printWorkouts(Iterable<WorkoutRoutine> workouts) {
        for (WorkoutRoutine workout : workouts) {
            System.out.println("  - " + workout);
        }
    }
}
