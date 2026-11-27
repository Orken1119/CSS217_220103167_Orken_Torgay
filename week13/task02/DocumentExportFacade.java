package week13.task02;

import java.util.List;

public class DocumentExportFacade {
    private final ContentValidator validator = new ContentValidator();
    private final MetadataStamp stamper = new MetadataStamp();
    private final DiskWriter writer = new DiskWriter();
    private ExportStrategy strategy;

    public DocumentExportFacade(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ExportStrategy strategy) {
        this.strategy = strategy;
    }

    public void exportReport(List<String[]> document, String outputPath) {
        if (!validator.isValid(document)) {
            throw new IllegalArgumentException("document cannot be empty");
        }
        String formatted = strategy.format(document);
        String out = stamper.stamp(formatted);
        writer.write(outputPath, out);
    }
}

