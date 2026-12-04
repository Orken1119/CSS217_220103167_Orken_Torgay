package week14.task16;

import java.util.HashMap;
import java.util.Map;

public interface DocumentRepository {
    String readDoc(String docId);
    void deleteDoc(String docId);
}

class ConfidentialVault implements DocumentRepository {
    private final Map<String, String> docs = new HashMap<>(Map.of(
        "doc-1", "Q4 Financial Summary",
        "doc-2", "HR Salary Bands"
    ));

    @Override
    public String readDoc(String docId) {
        return docs.getOrDefault(docId, "<not found>");
    }

    @Override
    public void deleteDoc(String docId) {
        docs.remove(docId);
        System.out.println("  [Vault] deleted " + docId);
    }
}

class RoleAccessProxy implements DocumentRepository {
    private final DocumentRepository vault;
    private final String role;

    RoleAccessProxy(DocumentRepository vault, String role) {
        this.vault = vault;
        this.role = role;
    }

    @Override
    public String readDoc(String docId) {
        return vault.readDoc(docId);
    }

    @Override
    public void deleteDoc(String docId) {
        if (!"Admin".equalsIgnoreCase(role)) {
            throw new SecurityException("access violation: role " + role + " cannot delete " + docId);
        }
        vault.deleteDoc(docId);
    }
}

