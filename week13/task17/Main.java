package week13.task17;

public class Main {
    public static void main(String[] args) {
        MatchmakingFacade mm = new MatchmakingFacade(new StrictSkillMmrStrategy());
        mm.findLobby("p-fast", 1850, 2, "EU");
        mm.findLobby("p-slow", 1850, 2, "EU");

        mm.setStrategy(new CasualQuickFillStrategy());
        mm.findLobby("p-casual", 1200, 1, "ASIA");
    }
}

