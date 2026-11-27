package week13.task06;

public interface FilterStrategy {
    int[][] apply(int[][] pixels);
    String filterName();
}

class GrayscaleFilter implements FilterStrategy {
    @Override
    public int[][] apply(int[][] pixels) {
        int[][] out = new int[pixels.length][pixels[0].length];
        for (int r = 0; r < pixels.length; r++) {
            for (int c = 0; c < pixels[r].length; c++) {
                out[r][c] = Math.min(255, pixels[r][c] / 2 + 40);
            }
        }
        return out;
    }

    @Override
    public String filterName() { return "Grayscale"; }
}

class SepiaToneFilter implements FilterStrategy {
    @Override
    public int[][] apply(int[][] pixels) {
        int[][] out = new int[pixels.length][pixels[0].length];
        for (int r = 0; r < pixels.length; r++) {
            for (int c = 0; c < pixels[r].length; c++) {
                out[r][c] = Math.min(255, (int)(pixels[r][c] * 0.85) + 25);
            }
        }
        return out;
    }

    @Override
    public String filterName() { return "SepiaTone"; }
}

class HighContrastFilter implements FilterStrategy {
    @Override
    public int[][] apply(int[][] pixels) {
        int[][] out = new int[pixels.length][pixels[0].length];
        for (int r = 0; r < pixels.length; r++) {
            for (int c = 0; c < pixels[r].length; c++) {
                out[r][c] = pixels[r][c] > 128 ? 255 : 0;
            }
        }
        return out;
    }

    @Override
    public String filterName() { return "HighContrast"; }
}

