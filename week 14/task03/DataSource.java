package week14.task03;

public interface DataSource {
    void writeData(String payload);
    String readData();
}

class FileDataSource implements DataSource {
    private final String name;
    private String stored = "";

    FileDataSource(String name) { this.name = name; }

    @Override
    public void writeData(String payload) {
        this.stored = payload;
        System.out.println("  [Disk:" + name + "] wrote: " + payload);
    }

    @Override
    public String readData() {
        return stored;
    }
}

class EncryptionDecorator implements DataSource {
    private final DataSource wrappee;

    EncryptionDecorator(DataSource wrappee) { this.wrappee = wrappee; }

    @Override
    public void writeData(String payload) {
        wrappee.writeData(shift(payload, 3));
    }

    @Override
    public String readData() {
        return shift(wrappee.readData(), -3);
    }

    private String shift(String s, int delta) {
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            ch[i] = (char)(ch[i] + delta);
        }
        return new String(ch);
    }
}

class CompressionDecorator implements DataSource {
    private final DataSource wrappee;

    CompressionDecorator(DataSource wrappee) { this.wrappee = wrappee; }

    @Override
    public void writeData(String payload) {
        wrappee.writeData("CMP[" + payload + "]");
    }

    @Override
    public String readData() {
        String raw = wrappee.readData();
        if (raw.startsWith("CMP[") && raw.endsWith("]")) {
            return raw.substring(4, raw.length()-1);
        }
        return raw;
    }
}

