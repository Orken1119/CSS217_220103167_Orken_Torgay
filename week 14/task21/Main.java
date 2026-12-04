package week14.task21;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        HeavyConfigStore shared = new HeavyConfigStore(Map.of("env", "prod", "timeout", "30"));
        ConfigDataset p1 = new CopyOnWriteProxy(shared);
        ConfigDataset p2 = new CopyOnWriteProxy(shared);

        System.out.println("p1 env=" + p1.getValue("env") + ", p2 env=" + p2.getValue("env"));
        p2.setValue("env", "staging");
        System.out.println("After p2 write -> p1 env=" + p1.getValue("env") + ", p2 env=" + p2.getValue("env"));
    }
}

