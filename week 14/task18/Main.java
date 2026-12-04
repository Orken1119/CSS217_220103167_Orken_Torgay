package week14.task18;

public class Main {
    public static void main(String[] args) {
        SmartConnectionProxy pool = new SmartConnectionProxy(new PhysicalDbConnection());
        DatabaseChannel c1 = pool.acquire();
        DatabaseChannel c2 = pool.acquire();

        c1.execute("SELECT 1");
        c1.release();
        c2.execute("SELECT NOW()");
        c2.release();
    }
}

