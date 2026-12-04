package week14.task14;

public class Main {
    public static void main(String[] args) {
        RepositoryQueryInterface repo = new DocumentQueryAdapter(new NoSqlDocumentDriver(), "users");
        System.out.println(repo.findByFilter("role", "student", 0, 10));
    }
}

