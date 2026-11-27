package week13.task09;

class BufferMonitor {
    double measureBandwidthMbps() { return 11.4; }
}

class VideoDecoder {
    void switchStream(String url, String res) {
        System.out.println("  [VideoDecoder] decoding " + url + " at " + res);
    }
}

class AudioSyncEngine {
    private long ptsMs = 0;

    void startSync() {
        ptsMs = 1200;
        System.out.println("  [AudioSync] locked at PTS=" + ptsMs + "ms");
    }

    void keepSync() {
        ptsMs += 40;
        System.out.println("  [AudioSync] seamless handoff at PTS=" + ptsMs + "ms");
    }
}

class SubtitleRenderer {
    void attach(String url) {
        System.out.println("  [Subtitles] loaded track for " + url);
    }
}

