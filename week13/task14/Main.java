package week13.task14;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> samples = List.of(132, 145, 152, 148, 138);
        WorkoutSessionFacade workout = new WorkoutSessionFacade(new CardioMetStrategy());
        workout.completeWorkout("u1", samples);

        workout.setStrategy(new StrengthLoadStrategy());
        workout.completeWorkout("u1", samples);

        workout.setStrategy(new HiitIntervalStrategy());
        workout.completeWorkout("u2", List.of(160, 174, 168, 172));
    }
}

