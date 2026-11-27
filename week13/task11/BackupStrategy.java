package week13.task11;

import java.util.List;

public interface BackupStrategy {
    List<String> selectFiles(List<String> allFiles);
    String label();
}

class FullBackupStrategy implements BackupStrategy {
    @Override
    public List<String> selectFiles(List<String> allFiles) {
        return allFiles;
    }

    @Override
    public String label() { return "FULL"; }
}

class IncrementalBackupStrategy implements BackupStrategy {
    @Override
    public List<String> selectFiles(List<String> allFiles) {
        return allFiles.subList(0, Math.min(1, allFiles.size()));
    }

    @Override
    public String label() { return "INCR"; }
}

class DifferentialBackupStrategy implements BackupStrategy {
    @Override
    public List<String> selectFiles(List<String> allFiles) {
        return allFiles.subList(0, Math.min(2, allFiles.size()));
    }

    @Override
    public String label() { return "DIFF"; }
}

