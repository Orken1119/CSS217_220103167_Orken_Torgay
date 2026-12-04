package week14.task12;

import java.util.HashMap;
import java.util.Map;

public interface BlobStorage {
    void upload(String bucket, String key, byte[] bytes);
    byte[] download(String bucket, String key);
}

class LegacyFtpClient {
    private final Map<String, byte[]> fs = new HashMap<>();
    private boolean connected = false;

    void openSession(String host) {
        connected = true;
        System.out.println("  [FTP] connected to " + host);
    }

    void putFile(String path, byte[] data) {
        if (!connected) throw new IllegalStateException("not connected");
        fs.put(path, data);
        System.out.println("  [FTP] STOR " + path + " (" + data.length + "B)");
    }

    byte[] getFile(String path) {
        if (!connected) throw new IllegalStateException("not connected");
        return fs.getOrDefault(path, new byte[0]);
    }
}

class FtpBlobAdapter implements BlobStorage {
    private final LegacyFtpClient ftp;
    private boolean ready = false;

    FtpBlobAdapter(LegacyFtpClient ftp) {
        this.ftp = ftp;
    }

    private void ensureSession() {
        if (!ready) {
            ftp.openSession("ftp.internal.local");
            ready = true;
        }
    }

    @Override
    public void upload(String bucket, String key, byte[] bytes) {
        ensureSession();
        ftp.putFile("/buckets/" + bucket + "/" + key, bytes);
    }

    @Override
    public byte[] download(String bucket, String key) {
        ensureSession();
        return ftp.getFile("/buckets/" + bucket + "/" + key);
    }
}

