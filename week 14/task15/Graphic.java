package week14.task15;

public interface Graphic {
    void display();
    String getDimensions();
}

class HighResImage implements Graphic {
    private final String file;
    private final String dims;

    HighResImage(String file, String dims) {
        this.file = file;
        this.dims = dims;
        System.out.println("  [Disk] loading heavy image " + file + "...");
    }

    @Override
    public void display() {
        System.out.println("  [Render] displaying " + file + " (" + dims + ")");
    }

    @Override
    public String getDimensions() { return dims; }
}

class ImageProxy implements Graphic {
    private final String file;
    private final String cachedDims;
    private HighResImage real;

    ImageProxy(String file, String cachedDims) {
        this.file = file;
        this.cachedDims = cachedDims;
    }

    @Override
    public String getDimensions() {
        return real != null ? real.getDimensions() : cachedDims;
    }

    @Override
    public void display() {
        if (real == null) {
            real = new HighResImage(file, cachedDims);
        }
        real.display();
    }
}

