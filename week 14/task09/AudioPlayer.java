package week14.task09;

public interface AudioPlayer {
    void play(String fileName);
}

class AdvancedCodecLibrary {
    void decodeFlac(String path) {
        System.out.println("  [Codec] decoding FLAC stream: " + path);
    }

    void decodeOgg(String path) {
        System.out.println("  [Codec] decoding OGG stream: " + path);
    }
}

class MediaFormatAdapter implements AudioPlayer {
    private final AdvancedCodecLibrary codec = new AdvancedCodecLibrary();

    @Override
    public void play(String fileName) {
        String low = fileName.toLowerCase();
        if (low.endsWith(".flac")) {
            codec.decodeFlac(fileName);
        } else if (low.endsWith(".ogg")) {
            codec.decodeOgg(fileName);
        } else {
            throw new IllegalArgumentException("unsupported format: " + fileName);
        }
    }
}

class StandardMp3Player implements AudioPlayer {
    private final MediaFormatAdapter adapter = new MediaFormatAdapter();

    @Override
    public void play(String fileName) {
        if (fileName.toLowerCase().endsWith(".mp3")) {
            System.out.println("  [MP3] playing " + fileName);
        } else {
            adapter.play(fileName);
        }
    }
}

