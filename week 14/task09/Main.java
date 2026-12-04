package week14.task09;

public class Main {
    public static void main(String[] args) {
        AudioPlayer player = new StandardMp3Player();
        player.play("track01.mp3");
        player.play("symphony.flac");
        player.play("podcast.ogg");
    }
}

