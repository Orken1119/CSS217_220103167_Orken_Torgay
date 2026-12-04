package week14.task16;

public class Main {
    public static void main(String[] args) {
        ConfidentialVault vault = new ConfidentialVault();
        DocumentRepository viewer = new RoleAccessProxy(vault, "Viewer");
        System.out.println("Viewer reads: " + viewer.readDoc("doc-1"));

        try {
            viewer.deleteDoc("doc-1");
        } catch (SecurityException e) {
            System.out.println("Blocked: " + e.getMessage());
        }

        DocumentRepository admin = new RoleAccessProxy(vault, "Admin");
        admin.deleteDoc("doc-1");
    }
}

