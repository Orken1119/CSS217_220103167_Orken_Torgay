package week13.task02;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String[]> rows = List.of(
            new String[]{"ID", "Item", "Qty"},
            new String[]{"101", "Keyboard", "4"},
            new String[]{"102", "Mouse", "12"}
        );

        DocumentExportFacade exporter = new DocumentExportFacade(new PlainTextExport());
        exporter.exportReport(rows, "out/report.txt");

        System.out.println();
        exporter.setStrategy(new CsvExport());
        exporter.exportReport(rows, "out/report.csv");

        System.out.println();
        exporter.setStrategy(new MarkdownExport());
        exporter.exportReport(rows, "out/report.md");
    }
}

