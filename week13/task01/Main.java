package week13.task01;

public class Main {
    public static void main(String[] args) {
        HomeLightingFacade lighting = new HomeLightingFacade(new EcoDimStrategy());
        lighting.applyScene("living-room");

        lighting.setStrategy(new ReadingFocusStrategy());
        lighting.applyScene("study");

        lighting.setStrategy(new AmbientPartyStrategy());
        lighting.applyScene("living-room");
        lighting.applyScene("garage");
    }
}
