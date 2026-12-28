import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class User {
    private String name;
    private int age;
    private String fitnessGoal;
    private final List<WorkoutRoutine> routines;

    public User(String name, int age, String fitnessGoal) {
        this.name = requireText(name, "name");
        if (age <= 0) {
            throw new IllegalArgumentException("age must be greater than zero");
        }
        this.age = age;
        this.fitnessGoal = requireText(fitnessGoal, "fitnessGoal");
        this.routines = new ArrayList<WorkoutRoutine>();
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

    public void setName(String name) {
        this.name = requireText(name, "name");
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("age must be greater than zero");
        }
        this.age = age;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = requireText(fitnessGoal, "fitnessGoal");
    }

    public List<WorkoutRoutine> getRoutines() {
        return Collections.unmodifiableList(new ArrayList<WorkoutRoutine>(routines));
    }

    public void addRoutine(WorkoutRoutine routine) {
        routines.add(Objects.requireNonNull(routine, "routine must not be null"));
    }

    @Override
    public String toString() {
        return name + ", age " + age + ", goal: " + fitnessGoal;
    }
}
