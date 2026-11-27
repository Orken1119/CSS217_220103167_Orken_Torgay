package week13.task17;

public class MatchmakingFacade {
    private final PlayerQueueManager queue = new PlayerQueueManager();
    private final RegionPingEvaluator ping = new RegionPingEvaluator();
    private final PartyBalanceValidator balance = new PartyBalanceValidator();
    private final GameServerProvisioner server = new GameServerProvisioner();
    private MatchmakingStrategy strategy;

    public MatchmakingFacade(MatchmakingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(MatchmakingStrategy strategy) {
        this.strategy = strategy;
    }

    public void findLobby(String playerId, int mmr, int partySize, String region) {
        if (!balance.isBalanced(partySize)) throw new IllegalArgumentException("invalid party size");
        int wait = queue.waitSeconds(playerId);
        MatchmakingStrategy active = strategy;
        if (wait > 60 && active.broaderFallback() != null) {
            System.out.println("  [Matchmaking] wait " + wait + "s exceeded threshold, falling back");
            active = active.broaderFallback();
        }
        int ms = ping.bestPingMs(region);
        server.provision(active.matchRule(mmr, ms), region);
    }
}

