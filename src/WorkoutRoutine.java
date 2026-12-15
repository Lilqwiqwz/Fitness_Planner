import java.util.Objects;

public class WorkoutRoutine {
    private String name;
    private String exerciseType;
    private int durationMinutes;

    public WorkoutRoutine(String name, String exerciseType, int durationMinutes) {
        this.name = name;
        this.exerciseType = exerciseType;
        this.durationMinutes = durationMinutes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public void setExerciseType(String exerciseType) {
        this.exerciseType = exerciseType;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        return name + " (" + exerciseType + ", " + durationMinutes + " min)";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkoutRoutine)) {
            return false;
        }
        WorkoutRoutine that = (WorkoutRoutine) other;
        return durationMinutes == that.durationMinutes
                && Objects.equals(name, that.name)
                && Objects.equals(exerciseType, that.exerciseType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, exerciseType, durationMinutes);
    }
}
