package week13.task02;

import java.time.LocalDate;
import java.util.List;

class ContentValidator {
    boolean isValid(List<String[]> doc) {
        return doc != null && !doc.isEmpty();
    }
}

class MetadataStamp {
    String stamp(String body) {
        return "# Generated: " + LocalDate.now() + "\n" + body;
    }
}

class DiskWriter {
    void write(String path, String data) {
        System.out.println("[DiskWriter] wrote " + data.length() + " chars to " + path);
        System.out.println(data.trim());
    }
}

