import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private int age;
    private String fitnessGoal;
    private final List<WorkoutRoutine> routines;

    public User(String name, int age, String fitnessGoal) {
        this.name = name;
        this.age = age;
        this.fitnessGoal = fitnessGoal;
        this.routines = new ArrayList<WorkoutRoutine>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }

    public List<WorkoutRoutine> getRoutines() {
        return routines;
    }

    public void addRoutine(WorkoutRoutine routine) {
        routines.add(routine);
    }

    @Override
    public String toString() {
        return name + ", age " + age + ", goal: " + fitnessGoal;
    }
}
