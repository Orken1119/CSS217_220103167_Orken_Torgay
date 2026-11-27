package week13.task04;

import java.util.List;

public class ArchiveFacade {
    private final FileReader reader = new FileReader();
    private final ChecksumGenerator checksum = new ChecksumGenerator();
    private final ArchivePackager packager = new ArchivePackager();
    private CompressionStrategy strategy;

    public ArchiveFacade(CompressionStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(CompressionStrategy strategy) {
        this.strategy = strategy;
    }

    public void createArchive(List<String> sourceFiles, String destination) {
        if (sourceFiles == null || sourceFiles.isEmpty()) {
            throw new IllegalArgumentException("no source files");
        }
        int totalCompressed = 0;
        StringBuilder hashes = new StringBuilder();
        for (String f : sourceFiles) {
            byte[] raw = reader.read(f);
            hashes.append(checksum.shaShort(raw));
            byte[] packed = strategy.compress(raw);
            totalCompressed += packed.length;
        }
        packager.pack(destination, strategy.mode(), totalCompressed, hashes.toString());
    }
}

