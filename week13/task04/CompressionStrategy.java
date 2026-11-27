package week13.task04;

public interface CompressionStrategy {
    byte[] compress(byte[] input);
    String mode();
}

class RunLengthCompression implements CompressionStrategy {
    @Override
    public byte[] compress(byte[] input) {
        // simple simulated RLE shrinkage
        int outLen = Math.max(1, (int)(input.length * 0.6));
        byte[] out = new byte[outLen];
        System.arraycopy(input, 0, out, 0, Math.min(input.length, outLen));
        return out;
    }

    @Override
    public String mode() { return "RLE"; }
}

class DictionaryCompression implements CompressionStrategy {
    @Override
    public byte[] compress(byte[] input) {
        int outLen = Math.max(1, (int)(input.length * 0.4));
        byte[] out = new byte[outLen];
        System.arraycopy(input, 0, out, 0, Math.min(input.length, outLen));
        return out;
    }

    @Override
    public String mode() { return "DICT"; }
}

class NoCompression implements CompressionStrategy {
    @Override
    public byte[] compress(byte[] input) {
        return input.clone();
    }

    @Override
    public String mode() { return "STORE"; }
}

