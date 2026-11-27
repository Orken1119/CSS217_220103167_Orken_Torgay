package week13.task06;

public class ImagePipelineFacade {
    private final ImageDecoder decoder = new ImageDecoder();
    private final ThumbnailResizer resizer = new ThumbnailResizer();
    private final ImageEncoder encoder = new ImageEncoder();
    private FilterStrategy strategy;

    public ImagePipelineFacade(FilterStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(FilterStrategy strategy) {
        this.strategy = strategy;
    }

    public void processImage(String inputPath, int width, int height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("invalid dimensions");
        System.out.println("Processing " + inputPath);
        int[][] raw = decoder.decode(inputPath);
        int[][] resized = resizer.resize(raw, width, height);
        int[][] filtered = strategy.apply(resized);
        encoder.save("thumb_" + inputPath, filtered, strategy.filterName());
    }
}

