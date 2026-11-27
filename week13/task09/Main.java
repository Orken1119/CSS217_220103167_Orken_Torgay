package week13.task09;

public class Main {
    public static void main(String[] args) {
        MediaPlayerFacade player = new MediaPlayerFacade(new BalancedAutoStrategy());
        player.playStream("https://cdn.example.com/lecture13.m3u8");

        System.out.println("\nSwitching to DataSaver:");
        player.changeQualityMode(new DataSaverStrategy());

        System.out.println("\nSwitching to UltraHD:");
        player.changeQualityMode(new UltraHdStrategy());
    }
}

