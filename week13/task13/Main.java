package week13.task13;

public class Main {
    public static void main(String[] args) {
        DataAccessFacade db = new DataAccessFacade(new LruEvictionStrategy());
        db.executeQuery("SELECT * FROM users WHERE id = ?", "1");
        db.executeQuery("SELECT * FROM users WHERE id = ?", "1"); // hit
        db.executeQuery("SELECT * FROM users WHERE id = ?", "2");

        db.setStrategy(new FifoEvictionStrategy());
        db.executeQuery("SELECT * FROM users WHERE id = ?", "3");
    }
}

