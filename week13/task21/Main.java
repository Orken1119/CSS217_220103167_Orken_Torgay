package week13.task21;

public class Main {
    public static void main(String[] args) {
        ReleaseFacade release = new ReleaseFacade(new BlueGreenRollout());
        release.deployRelease("api-v2.1.0");

        System.out.println();
        release.setStrategy(new CanaryTrafficRollout());
        release.deployRelease("api-v2.2.0-broken");
    }
}

