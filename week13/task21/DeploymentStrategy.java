package week13.task21;

public interface DeploymentStrategy {
    void rollout(String artifact);
    void rollback(String artifact);
}

class BlueGreenRollout implements DeploymentStrategy {
    @Override
    public void rollout(String artifact) {
        System.out.println("  [BlueGreen] shifting 100% traffic to green: " + artifact);
    }

    @Override
    public void rollback(String artifact) {
        System.out.println("  [BlueGreen] reverting router back to blue");
    }
}

class CanaryTrafficRollout implements DeploymentStrategy {
    @Override
    public void rollout(String artifact) {
        System.out.println("  [Canary] routing 10% traffic to " + artifact);
    }

    @Override
    public void rollback(String artifact) {
        System.out.println("  [Canary] draining 10% canary pool");
    }
}

class RollingBatchRollout implements DeploymentStrategy {
    @Override
    public void rollout(String artifact) {
        System.out.println("  [Rolling] updating pods in batches of 2 for " + artifact);
    }

    @Override
    public void rollback(String artifact) {
        System.out.println("  [Rolling] halting batch & restoring prior replicaSet");
    }
}

