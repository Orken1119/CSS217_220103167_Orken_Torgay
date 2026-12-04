package week14.task12;

public class Main {
    public static void main(String[] args) {
        BlobStorage storage = new FtpBlobAdapter(new LegacyFtpClient());
        storage.upload("logs", "2026-12-04.txt", "ok".getBytes());
        byte[] got = storage.download("logs", "2026-12-04.txt");
        System.out.println("Downloaded: " + new String(got));
    }
}

