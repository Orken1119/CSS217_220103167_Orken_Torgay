package week13.task09;

public class MediaPlayerFacade {
    private final BufferMonitor buffer = new BufferMonitor();
    private final VideoDecoder video = new VideoDecoder();
    private final AudioSyncEngine audio = new AudioSyncEngine();
    private final SubtitleRenderer subs = new SubtitleRenderer();
    private BitrateStrategy strategy;
    private String currentUrl;

    public MediaPlayerFacade(BitrateStrategy strategy) {
        this.strategy = strategy;
    }

    public void playStream(String streamUrl) {
        this.currentUrl = streamUrl;
        double bw = buffer.measureBandwidthMbps();
        String res = strategy.targetResolution(bw);
        video.switchStream(streamUrl, res);
        audio.startSync();
        subs.attach(streamUrl);
    }

    public void changeQualityMode(BitrateStrategy newStrategy) {
        this.strategy = newStrategy;
        if (currentUrl == null) return;
        double bw = buffer.measureBandwidthMbps();
        String res = strategy.targetResolution(bw);
        video.switchStream(currentUrl, res);
        audio.keepSync();
    }
}

