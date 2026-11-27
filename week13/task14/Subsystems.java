package week13.task14;

import java.util.List;

class HeartRateSensor {
    double averageBpm(List<Integer> samples) {
        int sum = 0;
        for (int s : samples) sum += s;
        return samples.isEmpty() ? 0 : (double) sum / samples.size();
    }
}

class SessionTimer {
    int durationMin(int sampleCount) {
        return Math.max(10, sampleCount * 5);
    }
}

class UserBiometricsStore {
    double weightKg(String userId) {
        return userId.equals("u1") ? 74.0 : 68.0;
    }
}

class ActivityLogRepository {
    void save(String userId, String mode, double kcal) {
        System.out.println("  [ActivityLog] " + userId + " | " + mode + " | " + Math.round(kcal) + " kcal");
    }
}

