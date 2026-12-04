package week14.task15;

public class Main {
    public static void main(String[] args) {
        Graphic img = new ImageProxy("panorama.raw", "7680x4320");
        System.out.println("Metadata dims: " + img.getDimensions());
        System.out.println("Now displaying:");
        img.display();
        img.display();
    }
}

