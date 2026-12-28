import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class WorkoutPool {
    private final List<WorkoutRoutine> workouts = new ArrayList<WorkoutRoutine>();

    public void addWorkout(WorkoutRoutine workout) {
        workouts.add(Objects.requireNonNull(workout, "workout must not be null"));
    }

    public List<WorkoutRoutine> getAllWorkouts() {
        return immutableCopy(workouts);
    }

    public List<WorkoutRoutine> filterByType(String exerciseType) {
        Objects.requireNonNull(exerciseType, "exerciseType must not be null");
        String requestedType = exerciseType.trim();
        if (requestedType.isEmpty()) {
            throw new IllegalArgumentException("exerciseType must not be blank");
        }

        List<WorkoutRoutine> matches = new ArrayList<WorkoutRoutine>();
        for (WorkoutRoutine workout : workouts) {
            if (workout.getExerciseType().equalsIgnoreCase(requestedType)) {
                matches.add(workout);
            }
        }
        return immutableCopy(matches);
    }

    public List<WorkoutRoutine> searchByName(String query) {
        Objects.requireNonNull(query, "query must not be null");
        String normalizedQuery = query.trim().toLowerCase(Locale.ROOT);
        List<WorkoutRoutine> matches = new ArrayList<WorkoutRoutine>();
        if (normalizedQuery.isEmpty()) {
            return immutableCopy(matches);
        }

        for (WorkoutRoutine workout : workouts) {
            if (workout.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                matches.add(workout);
            }
        }
        return immutableCopy(matches);
    }

    public List<WorkoutRoutine> sortByDuration() {
        List<WorkoutRoutine> sorted = new ArrayList<WorkoutRoutine>(workouts);
        Collections.sort(sorted, Comparator
                .comparingInt(WorkoutRoutine::getDurationMinutes)
                .thenComparing(WorkoutRoutine::getName, String.CASE_INSENSITIVE_ORDER));
        return immutableCopy(sorted);
    }

    public List<WorkoutRoutine> sortByName() {
        List<WorkoutRoutine> sorted = new ArrayList<WorkoutRoutine>(workouts);
        Collections.sort(sorted, Comparator.comparing(
                WorkoutRoutine::getName, String.CASE_INSENSITIVE_ORDER));
        return immutableCopy(sorted);
    }

    private static List<WorkoutRoutine> immutableCopy(List<WorkoutRoutine> source) {
        return Collections.unmodifiableList(new ArrayList<WorkoutRoutine>(source));
    }
}
