package week13.task21;

public class ReleaseFacade {
    private final ArtifactSignatureVerifier verifier = new ArtifactSignatureVerifier();
    private final SmokeTestRunner smoke = new SmokeTestRunner();
    private final LoadBalancerController lb = new LoadBalancerController();
    private final HealthProbeMonitor health = new HealthProbeMonitor();
    private DeploymentStrategy strategy;

    public ReleaseFacade(DeploymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(DeploymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void deployRelease(String buildArtifact) {
        if (!verifier.verify(buildArtifact)) throw new SecurityException("invalid artifact signature");
        if (!smoke.run(buildArtifact)) throw new IllegalStateException("smoke tests failed");

        strategy.rollout(buildArtifact);
        lb.syncRoutes();
        if (!health.isHealthy(buildArtifact)) {
            strategy.rollback(buildArtifact);
            System.out.println("  [ReleaseLog] ROLLBACK triggered for " + buildArtifact);
            return;
        }
        System.out.println("  [ReleaseLog] DEPLOYED " + buildArtifact);
    }
}

