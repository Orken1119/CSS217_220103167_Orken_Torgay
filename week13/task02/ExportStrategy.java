package week13.task02;

import java.util.List;

public interface ExportStrategy {
    String format(List<String[]> rows);
}

class PlainTextExport implements ExportStrategy {
    @Override
    public String format(List<String[]> rows) {
        StringBuilder sb = new StringBuilder();
        for (String[] r : rows) {
            sb.append(String.join(" | ", r)).append("\n");
        }
        return sb.toString();
    }
}

class CsvExport implements ExportStrategy {
    @Override
    public String format(List<String[]> rows) {
        StringBuilder sb = new StringBuilder();
        for (String[] r : rows) {
            for (int i = 0; i < r.length; i++) {
                if (i > 0) sb.append(",");
                sb.append("\"").append(r[i].replace("\"", "\"\"")).append("\"");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

class MarkdownExport implements ExportStrategy {
    @Override
    public String format(List<String[]> rows) {
        if (rows.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        String[] head = rows.get(0);
        sb.append("| ").append(String.join(" | ", head)).append(" |\n");
        sb.append("|");
        for (int i = 0; i < head.length; i++) sb.append(" --- |");
        sb.append("\n");
        for (int i = 1; i < rows.size(); i++) {
            sb.append("| ").append(String.join(" | ", rows.get(i))).append(" |\n");
        }
        return sb.toString();
    }
}

