import java.util.Objects;

public class StrengthWorkout extends WorkoutRoutine {
    private final int sets;
    private final int repetitionsPerSet;

    public StrengthWorkout(String name, int durationMinutes, int sets, int repetitionsPerSet) {
        super(name, durationMinutes);
        if (sets <= 0) {
            throw new IllegalArgumentException("sets must be greater than zero");
        }
        if (repetitionsPerSet <= 0) {
            throw new IllegalArgumentException("repetitionsPerSet must be greater than zero");
        }
        this.sets = sets;
        this.repetitionsPerSet = repetitionsPerSet;
    }

    public int getSets() {
        return sets;
    }

    public int getRepetitionsPerSet() {
        return repetitionsPerSet;
    }

    @Override
    public String getExerciseType() {
        return "Strength";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + sets + " sets x " + repetitionsPerSet + " reps";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        StrengthWorkout that = (StrengthWorkout) other;
        return sets == that.sets && repetitionsPerSet == that.repetitionsPerSet;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sets, repetitionsPerSet);
    }
}
