package week13.task06;

class ImageDecoder {
    int[][] decode(String path) {
        return new int[][]{{100, 150, 200}, {50, 120, 220}, {80, 180, 240}};
    }
}

class ThumbnailResizer {
    int[][] resize(int[][] px, int w, int h) {
        System.out.println("  [Resizer] scaling to " + w + "x" + h);
        return px;
    }
}

class ImageEncoder {
    void save(String path, int[][] px, String filter) {
        System.out.println("  [Encoder] saved " + path + " [" + filter + ", sample=" + px[0][0] + "]");
    }
}

