package week14.task21;

import java.util.HashMap;
import java.util.Map;

public interface ConfigDataset {
    String getValue(String key);
    void setValue(String key, String val);
}

class HeavyConfigStore implements ConfigDataset {
    private final Map<String, String> data;

    HeavyConfigStore(Map<String, String> initial) {
        this.data = new HashMap<>(initial);
        System.out.println("  [HeavyConfigStore] allocated store (" + data.size() + " keys)");
    }

    HeavyConfigStore copy() {
        System.out.println("  [HeavyConfigStore] cloning dataset on write");
        return new HeavyConfigStore(this.data);
    }

    @Override
    public String getValue(String key) {
        return data.get(key);
    }

    @Override
    public void setValue(String key, String val) {
        data.put(key, val);
    }
}

class CopyOnWriteProxy implements ConfigDataset {
    private HeavyConfigStore store;
    private boolean detached = false;

    CopyOnWriteProxy(HeavyConfigStore shared) {
        this.store = shared;
    }

    @Override
    public String getValue(String key) {
        return store.getValue(key);
    }

    @Override
    public void setValue(String key, String val) {
        if (!detached) {
            store = store.copy();
            detached = true;
        }
        store.setValue(key, val);
    }
}

