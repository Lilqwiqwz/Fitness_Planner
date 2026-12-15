public class FitnessApp {
    public static void main(String[] args) {
        User alex = new User("Neymar", 20, "Get stronger");
        User sam = new User("Ronaldo", 22, "Build endurance");

        WorkoutRoutine strengthWorkout =
                new WorkoutRoutine("Full Body", "Strength", 45);
        WorkoutRoutine sameStrengthWorkout =
                new WorkoutRoutine("Full Body", "Strength", 45);
        WorkoutRoutine cardioWorkout =
                new WorkoutRoutine("Morning Run", "Cardio", 30);

        alex.addRoutine(strengthWorkout);
        sam.addRoutine(cardioWorkout);

        System.out.println("=== Fitness Quest Planner ===");
        printUserAndRoutines(alex);
        printUserAndRoutines(sam);

        System.out.println();
        System.out.println("Are the two strength routines equal? "
                + strengthWorkout.equals(sameStrengthWorkout));
        System.out.println("Are the strength and cardio routines equal? "
                + strengthWorkout.equals(cardioWorkout));
    }

    private static void printUserAndRoutines(User user) {
        System.out.println();
        System.out.println(user);
        for (WorkoutRoutine routine : user.getRoutines()) {
            System.out.println("  - " + routine);
        }
    }
}
