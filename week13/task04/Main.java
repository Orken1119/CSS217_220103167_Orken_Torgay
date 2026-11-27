package week13.task04;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> files = List.of("notes.txt", "data.csv", "config.json");

        ArchiveFacade archiver = new ArchiveFacade(new RunLengthCompression());
        archiver.createArchive(files, "backup_rle.arc");

        archiver.setStrategy(new DictionaryCompression());
        archiver.createArchive(files, "backup_dict.arc");

        archiver.setStrategy(new NoCompression());
        archiver.createArchive(files, "backup_raw.arc");
    }
}

