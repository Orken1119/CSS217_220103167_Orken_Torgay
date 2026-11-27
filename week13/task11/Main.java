package week13.task11;

public class Main {
    public static void main(String[] args) {
        BackupFacade backup = new BackupFacade(new FullBackupStrategy());
        backup.runBackupJob("/var/data");

        backup.setStrategy(new IncrementalBackupStrategy());
        backup.runBackupJob("/var/data");

        backup.setStrategy(new DifferentialBackupStrategy());
        backup.runBackupJob("/var/data");
    }
}

