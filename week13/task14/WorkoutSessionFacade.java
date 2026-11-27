package week13.task14;

import java.util.List;

public class WorkoutSessionFacade {
    private final HeartRateSensor hr = new HeartRateSensor();
    private final SessionTimer timer = new SessionTimer();
    private final UserBiometricsStore bio = new UserBiometricsStore();
    private final ActivityLogRepository repo = new ActivityLogRepository();
    private CalorieCalculationStrategy strategy;

    public WorkoutSessionFacade(CalorieCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(CalorieCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void completeWorkout(String userId, List<Integer> telemetrySamples) {
        double avgHr = hr.averageBpm(telemetrySamples);
        int mins = timer.durationMin(telemetrySamples.size());
        double kg = bio.weightKg(userId);
        double kcal = strategy.estimate(avgHr, mins, kg);
        repo.save(userId, strategy.type(), kcal);
    }
}

