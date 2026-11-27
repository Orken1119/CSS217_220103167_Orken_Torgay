package week13.task11;

import java.util.ArrayList;
import java.util.List;

public class BackupFacade {
    private final FileScanner scanner = new FileScanner();
    private final AesEncryptor encryptor = new AesEncryptor();
    private final CloudStorageClient cloud = new CloudStorageClient();
    private final RetentionCleaner cleaner = new RetentionCleaner();
    private BackupStrategy strategy;

    public BackupFacade(BackupStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(BackupStrategy strategy) {
        this.strategy = strategy;
    }

    public void runBackupJob(String directory) {
        List<String> found = scanner.scan(directory);
        List<String> target = strategy.selectFiles(found);
        List<String> encrypted = new ArrayList<>();
        for (String f : target) {
            encrypted.add(encryptor.encrypt(f));
        }
        cloud.upload(strategy.label(), encrypted);
        cleaner.purgeExpired(30);
    }
}

