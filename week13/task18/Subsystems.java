package week13.task18;

import java.util.ArrayList;
import java.util.List;

class StreamReader {
    List<String> readAll(List<String> raw) { return raw; }
}

class SchemaValidator {
    boolean valid(String line) { return line != null && !line.isBlank(); }
}

class BatchBuffer {
    private final List<String> buf = new ArrayList<>();
    void add(String s) { buf.add(s); }
    List<String> flush() {
        List<String> copy = new ArrayList<>(buf);
        buf.clear();
        return copy;
    }
}

class SiemForwarder {
    private int attempts = 0;

    boolean send(List<String> records) {
        attempts++;
        if (attempts == 1) {
            System.out.println("  [SIEM] transient failure, will retry");
            return false;
        }
        System.out.println("  [SIEM] forwarded " + records.size() + " records: " + records);
        return true;
    }
}

