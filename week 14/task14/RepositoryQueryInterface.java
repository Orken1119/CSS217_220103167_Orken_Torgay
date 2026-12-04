package week14.task14;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface RepositoryQueryInterface {
    List<Map<String, String>> findByFilter(String field, String value, int offset, int limit);
}

class NoSqlDocumentDriver {
    List<Map<String, Object>> queryDocs(String collection, String filterExpr, String cursorToken, int pageSize) {
        System.out.println("  [NoSQL] db." + collection + ".find(" + filterExpr + ") cursor=" + cursorToken + " limit=" + pageSize);
        return List.of(
            Map.of("id", "u1", "tags", List.of("java", "patterns")),
            Map.of("id", "u2", "tags", List.of("sql"))
        );
    }
}

class DocumentQueryAdapter implements RepositoryQueryInterface {
    private final NoSqlDocumentDriver driver;
    private final String collection;

    DocumentQueryAdapter(NoSqlDocumentDriver driver, String collection) {
        this.driver = driver;
        this.collection = collection;
    }

    @Override
    public List<Map<String, String>> findByFilter(String field, String value, int offset, int limit) {
        String expr = "{\"" + field + "\":\"" + value + "\"}";
        String cursor = "cur_" + offset;
        List<Map<String, Object>> docs = driver.queryDocs(collection, expr, cursor, limit);

        List<Map<String, String>> out = new ArrayList<>();
        for (Map<String, Object> d : docs) {
            String tags = String.join(",", (List<String>) d.get("tags"));
            out.add(Map.of("id", String.valueOf(d.get("id")), "tags", tags));
        }
        return out;
    }
}

