package week13.task17;

class PlayerQueueManager {
    int waitSeconds(String playerId) {
        return playerId.equals("p-slow") ? 95 : 12;
    }
}

class RegionPingEvaluator {
    int bestPingMs(String region) { return region.equals("EU") ? 38 : 65; }
}

class PartyBalanceValidator {
    boolean isBalanced(int partySize) { return partySize >= 1 && partySize <= 5; }
}

class GameServerProvisioner {
    void provision(String rule, String region) {
        System.out.println("  [Provisioner] lobby ready in " + region + " (" + rule + ")");
    }
}

