import java.util.Objects;

public class CardioWorkout extends WorkoutRoutine {
    private final double distanceKilometers;

    public CardioWorkout(String name, int durationMinutes, double distanceKilometers) {
        super(name, durationMinutes);
        if (Double.isNaN(distanceKilometers) || Double.isInfinite(distanceKilometers)
                || distanceKilometers <= 0) {
            throw new IllegalArgumentException("distanceKilometers must be a positive finite number");
        }
        this.distanceKilometers = distanceKilometers;
    }

    public double getDistanceKilometers() {
        return distanceKilometers;
    }

    @Override
    public String getExerciseType() {
        return "Cardio";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + distanceKilometers + " km";
    }

    @Override
    public boolean equals(Object other) {
        if (!super.equals(other)) {
            return false;
        }
        CardioWorkout that = (CardioWorkout) other;
        return Double.compare(distanceKilometers, that.distanceKilometers) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), distanceKilometers);
    }
}
