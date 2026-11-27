package week13.task11;

import java.util.List;

class FileScanner {
    List<String> scan(String dir) {
        return List.of(dir + "/db.sqlite", dir + "/app.log", dir + "/env.cfg");
    }
}

class AesEncryptor {
    String encrypt(String file) {
        return "enc(" + file + ")";
    }
}

class CloudStorageClient {
    void upload(String label, List<String> payloads) {
        System.out.println("  [Cloud] uploaded " + payloads.size() + " files [" + label + "] -> " + payloads);
    }
}

class RetentionCleaner {
    void purgeExpired(int keepDays) {
        System.out.println("  [Retention] purged snapshots older than " + keepDays + " days");
    }
}

