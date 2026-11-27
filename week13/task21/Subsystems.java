package week13.task21;

class ArtifactSignatureVerifier {
    boolean verify(String artifact) { return artifact != null && !artifact.contains("unsigned"); }
}

class SmokeTestRunner {
    boolean run(String artifact) { return true; }
}

class LoadBalancerController {
    void syncRoutes() { System.out.println("  [LB] routes synced"); }
}

class HealthProbeMonitor {
    boolean isHealthy(String artifact) { return !artifact.contains("broken"); }
}

