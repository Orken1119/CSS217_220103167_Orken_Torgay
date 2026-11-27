package week13.task04;

class FileReader {
    byte[] read(String path) {
        return ("data-from-" + path + "-0000000000").getBytes();
    }
}

class ChecksumGenerator {
    String shaShort(byte[] data) {
        int h = 7;
        for (byte b : data) h = h * 31 + b;
        return Integer.toHexString(h);
    }
}

class ArchivePackager {
    void pack(String dest, String mode, int totalBytes, String hash) {
        System.out.println("[Archive] " + dest + " (" + mode + ", " + totalBytes + " bytes, crc=" + hash + ")");
    }
}

