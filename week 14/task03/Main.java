package week14.task03;

public class Main {
    public static void main(String[] args) {
        DataSource ds = new CompressionDecorator(new EncryptionDecorator(new FileDataSource("secret.dat")));
        String msg = "user=orken;role=admin";
        ds.writeData(msg);

        String restored = ds.readData();
        System.out.println("Restored: " + restored + " (match=" + msg.equals(restored) + ")");
    }
}

