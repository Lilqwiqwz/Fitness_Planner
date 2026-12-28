import java.util.Objects;

public abstract class WorkoutRoutine {
    private final String name;
    private final int durationMinutes;

    protected WorkoutRoutine(String name, int durationMinutes) {
        this.name = requireText(name, "name");
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("durationMinutes must be greater than zero");
        }
        this.durationMinutes = durationMinutes;
    }

    private static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");
        String trimmedValue = value.trim();
        if (trimmedValue.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return trimmedValue;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public abstract String getExerciseType();

    @Override
    public String toString() {
        return name + " (" + getExerciseType() + ", " + durationMinutes + " min)";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        WorkoutRoutine that = (WorkoutRoutine) other;
        return durationMinutes == that.durationMinutes
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name, durationMinutes);
    }
}
