package week13.task06;

public class Main {
    public static void main(String[] args) {
        ImagePipelineFacade pipe = new ImagePipelineFacade(new GrayscaleFilter());
        pipe.processImage("avatar.png", 128, 128);

        pipe.setStrategy(new SepiaToneFilter());
        pipe.processImage("banner.jpg", 320, 180);

        pipe.setStrategy(new HighContrastFilter());
        pipe.processImage("scan.png", 256, 256);
    }
}

